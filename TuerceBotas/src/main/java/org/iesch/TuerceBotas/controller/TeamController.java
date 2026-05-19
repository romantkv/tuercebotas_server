package org.iesch.TuerceBotas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.NewTeamRequestDTO;
import org.iesch.TuerceBotas.dto.responses.TeamResponseDTO;
import org.iesch.TuerceBotas.service.TeamService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping("{teamName}")
    private ResponseEntity<TeamResponseDTO> getByTeamName(@PathVariable String teamName){
        TeamResponseDTO response = teamService.getByTeamName(teamName);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    private ResponseEntity<TeamResponseDTO> addOne(@Valid @RequestBody NewTeamRequestDTO request){
        TeamResponseDTO response = teamService.addNewTeam(request);
        return ResponseEntity.ok(response);
    }
}
