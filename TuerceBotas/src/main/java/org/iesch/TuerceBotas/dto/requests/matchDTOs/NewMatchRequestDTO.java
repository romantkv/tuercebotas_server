package org.iesch.TuerceBotas.dto.requests.matchDTOs;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.MatchType;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewMatchRequestDTO {
    private LocalDate matchDate;
    private LocalTime matchTime;

    @NotNull
    private MatchType matchType;
    @NotNull
    private Boolean localMatch;

    @NotNull
    private String otherTeamUuid;
}
