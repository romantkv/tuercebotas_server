package org.iesch.TuerceBotas.dto.requests.teamDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamDetailsUpdateDTO {

    private String stadium;

    private Integer goalsScored;
    private Integer goalsReceived;
}
