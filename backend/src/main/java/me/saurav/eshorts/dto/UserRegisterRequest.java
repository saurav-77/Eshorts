package me.saurav.eshorts.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class UserRegisterRequest {
    @NotBlank(message = "name can't be empty")
    private String name;
    @NotBlank(message = "username can't be empty")
    @Size(min = 3, max = 16, message = "username should be >= 3 letters and <= 16 letters")
    private String username;
    @Email(message = "enter valid email")
    private String email;
    @Size(min = 4, message = "password length must be >= 4 characters")
    private String password;

}
