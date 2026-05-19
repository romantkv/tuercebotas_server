package org.iesch.TuerceBotas.controller;

import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.model.GameEntities.Team;
import org.iesch.TuerceBotas.service.TeamService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @GetMapping()
    private ResponseEntity<List<TeamResponseDTO>> getClassification(){
        ResponseEntity<List<TeamResponseDTO>> response = teamService.getClassification();
        return ResponseEntity.of(response);
    }
}
