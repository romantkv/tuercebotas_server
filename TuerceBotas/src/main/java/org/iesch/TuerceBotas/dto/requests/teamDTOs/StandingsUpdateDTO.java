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
public class StandingsUpdateDTO {

    @NotNull
    private Integer pointsToAdd;
    @NotNull
    private Integer scoredGoalsToAdd;
    @NotNull
    private Integer receivedGoalsToAdd;

}
