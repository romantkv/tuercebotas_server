package org.iesch.TuerceBotas.dto.responses;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.PlayerGoodFoot;
import org.iesch.TuerceBotas.model.Enums.PlayerPosition;
import org.iesch.TuerceBotas.model.Enums.PlayerStatus;
import org.iesch.TuerceBotas.model.GameEntities.Player;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlayerResponse {

    private UUID uuid;

    private String name;

    private String lastName;

    private Integer number;

    private PlayerPosition playerPosition;

    private PlayerGoodFoot goodFoot;

    private PlayerStatus playerStatus;

    private Integer yellowCards;
    private Integer redCards;
    private Integer goals;
    private Integer assists;

    public PlayerResponse(Player player){
        this.uuid = player.getUuid();
        this.name = player.getName();
        this.lastName = player.getLastName();
        this.number = player.getNumber();
        this.playerPosition = player.getPlayerPosition();
        this.goodFoot = player.getGoodFoot();
        this.playerStatus = player.getPlayerStatus();
        this.yellowCards = player.getYellowCards();
        this.redCards = player.getRedCards();
        this.goals = player.getGoals();
        this.assists = player.getAssists();
    }
}
