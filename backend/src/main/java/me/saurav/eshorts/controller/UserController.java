package me.saurav.eshorts.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import me.saurav.eshorts.dto.ProfileResponseDTO;
import me.saurav.eshorts.dto.RequestDeleteVideoDTO;
import me.saurav.eshorts.dto.RequestUploadVideoDTO;
import me.saurav.eshorts.service.UserService;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/users/{userid}/video/upload")
    public ResponseEntity<?> upload(@Valid @ModelAttribute RequestUploadVideoDTO video,
            @NotBlank(message = "username required") @PathVariable String userid) {
        userService.uploadVideo(userid, video.getTitle(), video.getFile());
        return ResponseEntity.ok(Map.of("message", "video uploaded successfully"));
    }

    @DeleteMapping("/users/{userid}/video/delete")
    public ResponseEntity<?> deleteVideo(@Valid @RequestBody RequestDeleteVideoDTO dto,
            @NotBlank(message = "userid can't be empty") @PathVariable String userid) {
        userService.deleteVideo(dto.getVideoid(), userid);
        return ResponseEntity.ok(Map.of("message", "video deleted successfully"));
    }

    @GetMapping("/videos")
    public ResponseEntity<?> getAllVideos() {
        List<?> res = userService.getAllVideos();
        return ResponseEntity.ok(res);
    }

    @GetMapping("/users/{userid}/videos")
    public ResponseEntity<?> getAllUserVideos(
            @NotBlank(message = "invalid request, username can't be empty") @PathVariable String userid) {
        ProfileResponseDTO result = userService.getProfile(userid);
        return ResponseEntity.ok(result);
    }

    // @PostMapping("/videos/{videoid}/likes/add")

}
