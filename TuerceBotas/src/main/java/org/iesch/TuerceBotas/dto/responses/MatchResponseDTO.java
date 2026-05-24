package org.iesch.TuerceBotas.dto.responses;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.MatchStatus;
import org.iesch.TuerceBotas.model.Enums.MatchType;
import org.iesch.TuerceBotas.model.GameEntities.Match;
import org.iesch.TuerceBotas.model.GameEntities.Team;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MatchResponseDTO {

    private UUID uuid;

    private LocalDate matchDate;
    private LocalTime matchTime;

    private MatchType matchType;

    private Boolean localMatch;

    private Integer homeGoals;
    private Integer awayGoals;

    private MatchStatus matchStatus;

    private UUID otherTeamUuid;

    public MatchResponseDTO(Match match){
        this.uuid = match.getUuid();
        this.matchDate = match.getMatchDate();
        this.matchTime = match.getMatchTime();
        this.matchType = match.getMatchType();
        this.localMatch = match.getLocalMatch();
        this.homeGoals = match.getHomeGoals();
        this.awayGoals = match.getAwayGoals();
        this.matchStatus = match.getMatchStatus();

        if (match.getOtherTeam() != null) {
            this.otherTeamUuid = match.getOtherTeam().getUuid();
        }
    }
}
