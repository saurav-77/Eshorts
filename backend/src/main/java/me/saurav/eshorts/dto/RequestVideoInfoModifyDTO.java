package me.saurav.eshorts.dto;

import jakarta.validation.constraints.NotBlank;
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
public class RequestVideoInfoModifyDTO {
    @NotBlank(message = "modifier username required")
    private String modifierUsername;
}
