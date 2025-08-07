package me.saurav.eshorts.modal;

import java.util.Set;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "video")
@NoArgsConstructor
@Getter
@Setter
@Builder
@AllArgsConstructor
public class Video {
    @Id
    private String id;
    private String userid;
    private String url;
    private String title;

    private Set<String> likes;

    private Set<String> dislikes;
}
