package org.iesch.TuerceBotas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.teamDTOs.NewTeamRequestDTO;
import org.iesch.TuerceBotas.dto.requests.teamDTOs.StandingsUpdateDTO;
import org.iesch.TuerceBotas.dto.requests.teamDTOs.TeamDetailsUpdateDTO;
import org.iesch.TuerceBotas.dto.requests.teamDTOs.TeamStatsUpdateDTO;
import org.iesch.TuerceBotas.dto.responses.TeamResponseDTO;
import org.iesch.TuerceBotas.service.TeamService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @GetMapping()
    private ResponseEntity<List<TeamResponseDTO>> getClassification(){
        List<TeamResponseDTO> response = teamService.getClassification();
        return ResponseEntity.ok(response);
    }

    @GetMapping("{teamUuid}")
    private ResponseEntity<TeamResponseDTO> getByUuid(@PathVariable String teamUuid){
        TeamResponseDTO response = teamService.getByUuid(teamUuid);
        return ResponseEntity.ok(response);
    }

    @GetMapping("name/{teamName}")
    private ResponseEntity<TeamResponseDTO> getByTeamName(@PathVariable String teamName){
        TeamResponseDTO response = teamService.getByTeamName(teamName);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    private ResponseEntity<TeamResponseDTO> addOne(@Valid @RequestBody NewTeamRequestDTO request){
        TeamResponseDTO response = teamService.addNewTeam(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PatchMapping("{teamUuid}/stats")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    private ResponseEntity<TeamResponseDTO> updateTeam(@Valid @RequestBody TeamStatsUpdateDTO request, @PathVariable String teamUuid){
        TeamResponseDTO response = teamService.updateTeamStats(teamUuid, request);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("{teamUuid}/details")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    private ResponseEntity<TeamResponseDTO> updateTeam(@Valid @RequestBody TeamDetailsUpdateDTO request, @PathVariable String teamUuid){
        TeamResponseDTO response = teamService.updateTeamDetails(teamUuid, request);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("{teamUuid}/standings")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    private ResponseEntity<TeamResponseDTO> updateTeamStats(@Valid @RequestBody StandingsUpdateDTO request, @PathVariable String teamUuid){
        TeamResponseDTO response = teamService.updateTeamStandings(UUID.fromString(teamUuid), request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("{teamUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    private ResponseEntity<TeamResponseDTO> deleteTeam(@PathVariable String teamUuid){
        teamService.deleteTeam(teamUuid);
        return ResponseEntity.noContent().build();
    }
}
