package me.saurav.eshorts.auth;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.saurav.eshorts.dto.UserLoginRequest;
import me.saurav.eshorts.dto.UserLoginResponse;
import me.saurav.eshorts.dto.UserRegisterRequest;
import me.saurav.eshorts.dto.UserRegisterResponse;
import me.saurav.eshorts.service.UserService;
import me.saurav.eshorts.util.JwtUtils;

@RestController
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    private final AuthenticationManager authenticationManager;

    private final JwtUtils jwtUtils;

    @PostMapping("/auth/register")
    public ResponseEntity<?> register(@Valid @RequestBody UserRegisterRequest userRegisterRequest) {
        if (userService.doUserExistByUserid(userRegisterRequest.getUsername())) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("username already exist");
        }
        UserRegisterResponse response = userService.save(userRegisterRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@Valid @RequestBody UserLoginRequest userLoginRequest) {

        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(userLoginRequest.getUsername(),
                        userLoginRequest.getPassword()));
        String username = authentication.getName();
        authentication = new UsernamePasswordAuthenticationToken(username, null, null);

        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwtToken = jwtUtils.generateTokenFromUsername(username);

        UserLoginResponse response = UserLoginResponse.builder().jwttoken(jwtToken)
                .username(username).message("login successful").build();

        return ResponseEntity.ok(response);

    }

}
