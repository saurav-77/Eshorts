package me.saurav.eshorts.mapper;

import org.springframework.stereotype.Component;

import me.saurav.eshorts.dto.ResponseVideoDTO;
import me.saurav.eshorts.modal.Video;

@Component
public class VideoMapper {
    public ResponseVideoDTO toResponseVideoDTO(Video video) {
        ResponseVideoDTO dto = ResponseVideoDTO.builder()
                .dislikes(video.getDislikes().size())
                .likes(video.getLikes().size())
                .id(video.getId())
                .title(video.getTitle())
                .url(video.getUrl())
                .userid(video.getUserid())
                .build();
        return dto;
    }
}
