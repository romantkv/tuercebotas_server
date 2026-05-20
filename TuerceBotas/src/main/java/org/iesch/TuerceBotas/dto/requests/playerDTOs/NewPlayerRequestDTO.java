package org.iesch.TuerceBotas.dto.requests.playerDTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.PlayerGoodFoot;
import org.iesch.TuerceBotas.model.Enums.PlayerPosition;
import org.iesch.TuerceBotas.model.Enums.PlayerStatus;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewPlayerRequestDTO {
    @NotBlank
    private String name;

    @NotBlank
    private String lastName;

    @NotNull
    private Integer number;

    @NotNull
    private PlayerPosition playerPosition;

    @NotNull
    private PlayerGoodFoot goodFoot;

    @NotNull
    private PlayerStatus playerStatus;
}
