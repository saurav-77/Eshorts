package me.saurav.eshorts.config;

import java.util.HashMap;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.cloudinary.Cloudinary;
import com.fasterxml.jackson.databind.ObjectMapper;

@Configuration
public class ApplicationConfig {
    @Value("${CLD_NAME}")
    private String cloud_name;
    @Value("${CLD_API_KEY}")
    private String api_key;

    @Value("${CLD_API_SECRET}")
    private String api_secret;

    @Bean
    public PasswordEncoder getPasswordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

    @Bean
    public Cloudinary cloudinary() {
        Map<String, String> map = new HashMap<>();
        map.put("cloud_name", cloud_name);
        map.put("api_key", api_key);
        map.put("api_secret", api_secret);
        return new Cloudinary(map);

    }

//    @Bean
//    public ModelMapper mapper() {
//        return new ModelMapper();
//    }

    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }


}
