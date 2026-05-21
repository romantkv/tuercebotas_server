package org.iesch.TuerceBotas.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.GameEntities.Team;

import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamResponseDTO {

    private UUID uuid;

    private String name;
    private String abbreviation;
    private String stadium;
    private String imageUrl;

    private Integer playedMatches;
    private Integer matchesWon;
    private Integer matchesDrawn;
    private Integer matchesLost;

    private Integer goalsScored;
    private Integer goalsReceived;
    private Integer points;

    private Boolean isMyTeam;

    private List<MatchResponseDTO> matches;

    public TeamResponseDTO(Team team) {
        this.uuid = team.getUuid();
        this.name = team.getName();
        this.abbreviation = team.getAbbreviation();
        this.stadium = team.getStadium();
        this.imageUrl = team.getImageName();
        this.playedMatches = team.getPlayedMatches();
        this.matchesWon = team.getMatchesWon();
        this.matchesDrawn = team.getMatchesDrawn();
        this.matchesLost = team.getMatchesLost();
        this.goalsScored = team.getGoalsScored();
        this.goalsReceived = team.getGoalsReceived();
        this.points = team.getPoints();

        this.isMyTeam = team.getIsMyTeam();

        this.matches = team.getMatches().stream().map(MatchResponseDTO::new).toList();
    }
}
