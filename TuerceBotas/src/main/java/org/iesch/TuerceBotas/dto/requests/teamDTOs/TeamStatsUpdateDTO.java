package org.iesch.TuerceBotas.dto.requests.teamDTOs;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamStatsUpdateDTO {

    @NotNull
    private Integer playedMatches;
    @NotNull
    private Integer matchesWon;
    @NotNull
    private Integer matchesDrawn;
    @NotNull
    private Integer matchesLost;
    @NotNull
    private Integer points;
}
