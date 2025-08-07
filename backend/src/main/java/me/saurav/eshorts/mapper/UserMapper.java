package me.saurav.eshorts.mapper;

import java.util.HashSet;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import me.saurav.eshorts.dto.UserRegisterRequest;
import me.saurav.eshorts.dto.UserRegisterResponse;
import me.saurav.eshorts.modal.UserModal;

@RequiredArgsConstructor
@Component
public class UserMapper {
    private final PasswordEncoder passwordEncoder;

    public UserModal toUser(UserRegisterRequest userRegisterRequest) {
        UserModal user = UserModal.builder()
                .userid(userRegisterRequest.getUsername())
                .email(userRegisterRequest.getEmail())
                .password(passwordEncoder.encode(userRegisterRequest.getPassword()))
                .name(userRegisterRequest.getName())
                .videoIds(new HashSet<>())
                .subscribers(new HashSet<>())
                .build();
        return user;
    }

    public UserRegisterResponse toUserRegisterResponse(UserModal user) {
        UserRegisterResponse response = UserRegisterResponse.builder()
                .username(user.getUserid())
                .email(user.getEmail())
                .name(user.getName())
                .message("Account created successfully!")
                .build();
        return response;
    }
}
