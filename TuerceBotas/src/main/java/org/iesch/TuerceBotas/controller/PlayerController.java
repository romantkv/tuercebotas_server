package org.iesch.TuerceBotas.controller;

import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.NewPlayerRequestDTO;
import org.iesch.TuerceBotas.dto.requests.PlayerStatusUpdateDTO;
import org.iesch.TuerceBotas.dto.requests.PlayerUpdateDTO;
import org.iesch.TuerceBotas.dto.responses.PlayerResponse;
import org.iesch.TuerceBotas.service.PlayerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/players")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService playerService;

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<PlayerResponse> createPlayer(@RequestBody NewPlayerRequestDTO request){
        PlayerResponse response = playerService.createPlayer(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("{playerUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<PlayerResponse> getOnePlayer(@PathVariable String playerUuid){
        PlayerResponse response = playerService.findOnePlayer(playerUuid);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<List<PlayerResponse>> getAllPlayers(){
        List<PlayerResponse> response = playerService.findAll();
        return ResponseEntity.ok(response);
    }

    @PatchMapping("{playerUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<PlayerResponse> updatePLayer(@PathVariable String playerUuid, @RequestBody PlayerUpdateDTO request){
        PlayerResponse response = playerService.updatePlayer(playerUuid,request);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("{playerUuid}/stats")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<PlayerResponse> updateStats(@PathVariable String playerUuid, @RequestBody PlayerStatusUpdateDTO request){
        PlayerResponse response = playerService.updateStats(playerUuid, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("{playerUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<PlayerResponse> deletePlayer(@PathVariable String playerUuid){
        playerService.deletePlayer(playerUuid);
        return ResponseEntity.noContent().build();
    }

}
