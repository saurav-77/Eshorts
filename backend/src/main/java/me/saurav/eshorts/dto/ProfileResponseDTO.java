package me.saurav.eshorts.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ProfileResponseDTO {
    private String name;

    private String userid;

    private Integer subscribers;


    List<ResponseVideoDTO> videos;
}
