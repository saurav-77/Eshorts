package me.saurav.eshorts.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResponseVideoDTO {
    private String id;
    private String userid;
    private String url;
    private String title;
    private Integer likes;
    private Integer dislikes;
}
