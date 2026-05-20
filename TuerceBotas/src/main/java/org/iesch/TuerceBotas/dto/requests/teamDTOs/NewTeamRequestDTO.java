package org.iesch.TuerceBotas.dto.requests.teamDTOs;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewTeamRequestDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String abbreviation;

    @NotBlank
    private String stadium;
}
