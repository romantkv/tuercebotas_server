package org.iesch.TuerceBotas.controller;

import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.playerDTOs.NewPlayerRequestDTO;
import org.iesch.TuerceBotas.dto.requests.playerDTOs.PlayerStatusUpdateDTO;
import org.iesch.TuerceBotas.dto.requests.playerDTOs.PlayerUpdateDTO;
import org.iesch.TuerceBotas.dto.responses.PlayerResponseDTO;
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
    public ResponseEntity<PlayerResponseDTO> createPlayer(@RequestBody NewPlayerRequestDTO request){
        PlayerResponseDTO response = playerService.createPlayer(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("{playerUuid}")
    public ResponseEntity<PlayerResponseDTO> getOnePlayer(@PathVariable String playerUuid){
        PlayerResponseDTO response = playerService.findOnePlayer(playerUuid);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<PlayerResponseDTO>> getAllPlayers(){
        List<PlayerResponseDTO> response = playerService.findAll();
        return ResponseEntity.ok(response);
    }

    @PatchMapping("{playerUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<PlayerResponseDTO> updatePLayer(@PathVariable String playerUuid, @RequestBody PlayerUpdateDTO request){
        PlayerResponseDTO response = playerService.updatePlayer(playerUuid,request);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("{playerUuid}/stats")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<PlayerResponseDTO> updateStats(@PathVariable String playerUuid, @RequestBody PlayerStatusUpdateDTO request){
        PlayerResponseDTO response = playerService.updateStats(playerUuid, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("{playerUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<PlayerResponseDTO> deletePlayer(@PathVariable String playerUuid){
        playerService.deletePlayer(playerUuid);
        return ResponseEntity.noContent().build();
    }

}
