package org.iesch.TuerceBotas.service;

import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.NewTeamRequestDTO;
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
}
