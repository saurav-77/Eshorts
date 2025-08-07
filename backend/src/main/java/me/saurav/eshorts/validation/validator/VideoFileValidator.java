package me.saurav.eshorts.validation.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import me.saurav.eshorts.validation.VideoFile;

import org.springframework.web.multipart.MultipartFile;

public class VideoFileValidator implements ConstraintValidator<VideoFile, MultipartFile> {

    private static final long MAX_SIZE = 10 * 1024 * 1024; // 10 MB

    @Override
    public void initialize(VideoFile constraintAnnotation) {
    }

    @Override
    public boolean isValid(MultipartFile file, ConstraintValidatorContext context) {
        if (file == null || file.isEmpty()) {
            return true;
        }

        String contentType = file.getContentType();
        long size = file.getSize();

        if (contentType == null || !contentType.startsWith("video/")) {
            return false;
        }

        return size <= MAX_SIZE;
    }
}
