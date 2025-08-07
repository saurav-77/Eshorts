package me.saurav.eshorts.modal;

import java.util.Set;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "user")

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserModal {
    private String name;

    @Id
    private String userid;

    Set<String> subscribers;

    @Indexed(unique = true)
    private String email;

    private String password;

    private Set<String> videoIds;
}
