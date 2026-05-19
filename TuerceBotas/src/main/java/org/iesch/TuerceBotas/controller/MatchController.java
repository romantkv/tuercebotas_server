package org.iesch.TuerceBotas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.NewMatchRequestDTO;
import org.iesch.TuerceBotas.dto.responses.MatchResponseDTO;
import org.iesch.TuerceBotas.model.GameEntities.Match;
import org.iesch.TuerceBotas.service.MatchService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/matches")
@RequiredArgsConstructor
public class MatchController {

    private static MatchService matchService;

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<MatchResponseDTO> createMatch(@Valid @RequestBody NewMatchRequestDTO request){
        MatchResponseDTO response = matchService.createMatch(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<MatchResponseDTO>> getAllMatches(){
        List<MatchResponseDTO> response = matchService.getAllMatches();
        return ResponseEntity.ok(response);
    }

    @GetMapping("{matchUuid}")
    public ResponseEntity<MatchResponseDTO> getOneMatch(@PathVariable String matchUuid){
        MatchResponseDTO response = matchService.getOneMatch(matchUuid);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/start")
    public ResponseEntity<MatchResponseDTO> startMatch(){
        MatchResponseDTO response = matchService.startMatch();
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/homeGoal")
    public ResponseEntity<MatchResponseDTO> homeGoalScored(){
        MatchResponseDTO response = matchService.homeGoalScored();
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/awayGoal")
    public ResponseEntity<MatchResponseDTO> awayGoalScored(){
        MatchResponseDTO response = matchService.awayGoalScored();
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/end")
    public ResponseEntity<MatchResponseDTO> endMatch(){
        MatchResponseDTO response = matchService.endGame();
        return ResponseEntity.ok(response);
    }
}
