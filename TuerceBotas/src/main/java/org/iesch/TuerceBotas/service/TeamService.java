package org.iesch.TuerceBotas.service;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.teamDTOs.NewTeamRequestDTO;
import org.iesch.TuerceBotas.dto.requests.teamDTOs.StandingsUpdateDTO;
import org.iesch.TuerceBotas.dto.requests.teamDTOs.TeamDetailsUpdateDTO;
import org.iesch.TuerceBotas.dto.requests.teamDTOs.TeamStatsUpdateDTO;
import org.iesch.TuerceBotas.dto.responses.TeamResponseDTO;
import org.iesch.TuerceBotas.exceptions.BusinessException;
import org.iesch.TuerceBotas.exceptions.ResourceNotFoundException;
import org.iesch.TuerceBotas.model.GameEntities.Team;
import org.iesch.TuerceBotas.repository.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;

    public List<TeamResponseDTO> getClassification() {
        List<Team> classification = teamRepository.getClassification();
        return classification.stream().map(TeamResponseDTO::new).toList();
    }

    public TeamResponseDTO getByUuid(String uuid) {
        Team team = teamRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("No such team in the system"));
        return new TeamResponseDTO(team);
    }

    public TeamResponseDTO getByTeamName(String name) {
        Team team = teamRepository.findByName(name).orElseThrow(()->
                new ResourceNotFoundException("No such team in the system"));
        return new TeamResponseDTO(team);
    }

    public TeamResponseDTO addNewTeam(NewTeamRequestDTO request) {
        if (request.getAbbreviation().length() > 3){
            throw new BusinessException("The abbreviation must be 3 characters or shorter");
        }

        Team newTeam = Team.builder()
                .name(request.getName())
                .abbreviation(request.getAbbreviation().trim())
                .stadium(request.getStadium())
                .imageUrl("/images/"+request.getAbbreviation().trim().toLowerCase()+".png").build();

        return new TeamResponseDTO(teamRepository.save(newTeam));
    }

    @Transactional
    public TeamResponseDTO updateTeamStats(String uuid, @Valid TeamStatsUpdateDTO request) {
        Team team = teamRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("No such team in the system"));

        int sumGames = request.getMatchesWon() + request.getMatchesDrawn() + request.getMatchesLost();
        int expectedPoints = request.getMatchesWon() * 3 + request.getMatchesDrawn();

        if (!request.getPlayedMatches().equals(sumGames)){
            throw new BusinessException("Incoherent match data");
        }

        if (!request.getPoints().equals(expectedPoints)){
            throw new BusinessException("Incoherent point data");
        }

        team.setPlayedMatches(request.getPlayedMatches());
        team.setMatchesWon(request.getMatchesWon());
        team.setMatchesDrawn(request.getMatchesDrawn());
        team.setMatchesLost(request.getMatchesLost());
        team.setPoints(request.getPoints());

        return new TeamResponseDTO(team);
    }

    @Transactional
    public TeamResponseDTO updateTeamStandings(UUID uuid, @Valid StandingsUpdateDTO request) {
        Team team = teamRepository.findByUuid(uuid).orElseThrow(()->
                new ResourceNotFoundException("No such team in the system"));

        switch (request.getPointsToAdd()){
            case 3 -> {
                if (request.getScoredGoalsToAdd() <= request.getReceivedGoalsToAdd()){
                    throw new BusinessException("Goals dont match the points you're trying to add");
                }
                team.setMatchesWon(team.getMatchesWon()+1);
            }
            case 1 -> {
                if (!request.getScoredGoalsToAdd().equals(request.getReceivedGoalsToAdd())){
                    throw new BusinessException("Goals dont match the points you're trying to add");
                }
                team.setMatchesDrawn(team.getMatchesDrawn()+1);
            }
            case 0 -> {
                if (request.getScoredGoalsToAdd() >= request.getReceivedGoalsToAdd()){
                    throw new BusinessException("Goals dont match the points you're trying to add");
                }
                team.setMatchesLost(team.getMatchesLost()+1);
            }
            default -> throw new BusinessException("Incorrect amount of points trying to be added");
        }

        team.setPlayedMatches(team.getPlayedMatches()+1);
        team.setPoints(team.getPoints()+ request.getPointsToAdd());
        team.setGoalsScored(team.getGoalsScored()+ request.getScoredGoalsToAdd());
        team.setGoalsReceived(team.getGoalsReceived()+request.getReceivedGoalsToAdd());

        return new TeamResponseDTO(team);
    }

    public void deleteTeam(String uuid) {
        Team team = teamRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("No such team in the system"));
        teamRepository.delete(team);
    }

    @Transactional
    public TeamResponseDTO updateTeamDetails(String uuid, @Valid TeamDetailsUpdateDTO request) {
        Team team = teamRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("No such team in the system"));

        team.setStadium(request.getStadium() != null ? request.getStadium() : team.getStadium());
        team.setGoalsReceived(request.getGoalsReceived() != null ? request.getGoalsReceived() : team.getGoalsReceived());
        team.setGoalsScored(request.getGoalsScored() != null ? request.getGoalsScored() : team.getGoalsScored());

        return new TeamResponseDTO(team);
    }
}
