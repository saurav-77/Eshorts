package me.saurav.eshorts.dto;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import me.saurav.eshorts.validation.VideoFile;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class RequestUploadVideoDTO {
    @NotBlank(message = "Title is required")
    private String title;

    @NotNull(message = "File is required")
    @VideoFile
    private MultipartFile file;

}
