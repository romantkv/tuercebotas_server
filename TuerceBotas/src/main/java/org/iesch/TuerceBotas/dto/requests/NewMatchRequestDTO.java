package org.iesch.TuerceBotas.dto.requests;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.MatchStatus;
import org.iesch.TuerceBotas.model.Enums.MatchType;
import org.iesch.TuerceBotas.model.GameEntities.Team;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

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

    private String otherTeamUuid;
}
