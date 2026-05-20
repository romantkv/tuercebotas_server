package org.iesch.TuerceBotas.dto.requests.playerDTOs;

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
public class PlayerUpdateDTO {
    private String name;
    private String lastName;
    private Integer number;
    private PlayerPosition playerPosition;
    private PlayerGoodFoot goodFoot;
    private PlayerStatus playerStatus;
    private Integer goals;
    private Integer assists;
    private Integer yellowCards;
    private Integer redCards;
}
