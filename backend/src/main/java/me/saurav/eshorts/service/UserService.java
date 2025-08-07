package me.saurav.eshorts.service;

import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

import lombok.RequiredArgsConstructor;
import me.saurav.eshorts.dto.ProfileResponseDTO;
import me.saurav.eshorts.dto.ResponseVideoDTO;
import me.saurav.eshorts.dto.UserRegisterRequest;
import me.saurav.eshorts.dto.UserRegisterResponse;
import me.saurav.eshorts.exception.CustomApiException;
import me.saurav.eshorts.mapper.UserMapper;
import me.saurav.eshorts.mapper.VideoMapper;
import me.saurav.eshorts.modal.UserModal;
import me.saurav.eshorts.modal.Video;
import me.saurav.eshorts.repository.UserRepository;
import me.saurav.eshorts.repository.VideoRepository;

@RequiredArgsConstructor
@Component
public class UserService {

    private final UserRepository userRepository;

    private final Cloudinary cloudinary;

    private final UserMapper userMapper;

    private final VideoRepository videoRepository;

    private final MongoTemplate mongoTemplate;

    private final VideoMapper videoMapper;

    public UserRegisterResponse save(UserRegisterRequest userRegisterRequest) {
        UserModal savedUser = userRepository.save(userMapper.toUser(userRegisterRequest));
        return userMapper.toUserRegisterResponse(savedUser);
    }

    public UserModal save(UserModal user) {
        return userRepository.save(user);
    }

    public boolean doUserExistByUserid(String userid) {
        return userRepository.existsById(userid);
    }

    public Optional<UserModal> findUserByUserid(String userid) {
        return userRepository.findById(userid);
    }

    public void uploadVideo(String userid, String title, MultipartFile file) {

        UserModal user = userRepository.findById(userid).orElseThrow(
                () -> new CustomApiException(HttpStatus.BAD_REQUEST, "file upload failed. video owner doesn't exit"));

        String uri = null;
        try {
            Map<?, ?> uploadResult = cloudinary
                    .uploader()
                    .upload(file.getBytes(), ObjectUtils.asMap("resource_type", "video"));

            uri = uploadResult.get("secure_url").toString();

        } catch (IOException e) {
            throw new CustomApiException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "video upload failed, try again later.");
        }
        if (uri == null)
            throw new CustomApiException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "video upload failed, try again later.");

        Video video = Video.builder().likes(new HashSet<>()).dislikes(new HashSet<>()).userid(userid).url(uri)
                .title(title).build();

        videoRepository.save(video);
    }

    public void deleteVideo(String videoid, String userid) {
        Query checkQuery = new Query(
                Criteria.where("_id").is(userid).and("videoIds").is(videoid));

        boolean userHasVideo = mongoTemplate.exists(checkQuery, UserModal.class);
        if (!userHasVideo) {
            throw new CustomApiException(HttpStatus.BAD_REQUEST, "user dosn't own this video");
        }
        Update update = new Update().pull("videoIds", videoid);
        mongoTemplate.updateFirst(checkQuery, update, UserModal.class);

        Query deleteVideoQuery = new Query(Criteria.where("_id").is(videoid));
        mongoTemplate.remove(deleteVideoQuery, Video.class);
    }

    public List<ResponseVideoDTO> getAllVideos() {
        List<Video> res = mongoTemplate.findAll(Video.class);
        Collections.shuffle(res);

        return res.stream().map(v -> videoMapper.toResponseVideoDTO(v)).toList();
    }

    public ProfileResponseDTO getProfile(String userid) {
        UserModal user = findUserByUserid(userid).orElseThrow(
                () -> new CustomApiException(HttpStatus.BAD_REQUEST, "invalid request, username does not exist"));
        Query query = new Query();
        query.addCriteria(Criteria.where("userid").is(userid));
        List<Video> res = mongoTemplate.find(query, Video.class);

        List<ResponseVideoDTO> rep = res.stream().map(v -> videoMapper.toResponseVideoDTO(v)).toList();

        ProfileResponseDTO dto = ProfileResponseDTO.builder()
                .name(user.getName())
                .videos(rep)
                .subscribers(user.getSubscribers().size())
                .userid(user.getUserid())
                .build();
        return dto;
    }

}