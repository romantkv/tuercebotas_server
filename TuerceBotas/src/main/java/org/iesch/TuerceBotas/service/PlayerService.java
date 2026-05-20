package org.iesch.TuerceBotas.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.playerDTOs.NewPlayerRequestDTO;
import org.iesch.TuerceBotas.dto.requests.playerDTOs.PlayerStatusUpdateDTO;
import org.iesch.TuerceBotas.dto.requests.playerDTOs.PlayerUpdateDTO;
import org.iesch.TuerceBotas.dto.responses.PlayerResponseDTO;
import org.iesch.TuerceBotas.exceptions.ResourceNotFoundException;
import org.iesch.TuerceBotas.model.GameEntities.Player;
import org.iesch.TuerceBotas.repository.PlayerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;


    public PlayerResponseDTO createPlayer(NewPlayerRequestDTO request) {
        Player player = Player.builder()
                .name(request.getName())
                .lastName(request.getLastName())
                .number(request.getNumber())
                .playerPosition(request.getPlayerPosition())
                .goodFoot(request.getGoodFoot())
                .playerStatus(request.getPlayerStatus()).build();

        return new PlayerResponseDTO(playerRepository.save(player));
    }

    public PlayerResponseDTO findOnePlayer(String uuid) {
        Player player = playerRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("No such player in the system"));
        return new PlayerResponseDTO(player);
    }

    public List<PlayerResponseDTO> findAll() {
        List<Player> players = playerRepository.findAll();

        return players.stream().map(PlayerResponseDTO::new).toList();
    }

    @Transactional
    public PlayerResponseDTO updatePlayer(String uuid, PlayerUpdateDTO request) {
        Player player = playerRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("No such player in the system"));

        player.setName(request.getName() != null && !request.getName().isBlank()? request.getName() : player.getName());
        player.setLastName(request.getLastName() != null && !request.getLastName().isBlank()? request.getLastName() : player.getLastName());
        player.setNumber(request.getNumber() != null ? request.getNumber() : player.getNumber());
        player.setPlayerPosition(request.getPlayerPosition() != null ? request.getPlayerPosition() : player.getPlayerPosition());
        player.setGoodFoot(request.getGoodFoot() != null ? request.getGoodFoot() : player.getGoodFoot());
        player.setPlayerStatus(request.getPlayerStatus() != null ? request.getPlayerStatus() : player.getPlayerStatus());
        player.setGoals(request.getGoals() != null ? request.getGoals() : player.getGoals());
        player.setAssists(request.getAssists() != null ? request.getAssists() : player.getAssists());
        player.setYellowCards(request.getYellowCards() != null ? request.getYellowCards() : player.getYellowCards());
        player.setRedCards(request.getRedCards() != null ? request.getRedCards() : player.getRedCards());

        return new PlayerResponseDTO(player);
    }

    @Transactional
    public PlayerResponseDTO updateStats(String uuid, PlayerStatusUpdateDTO request) {
        Player player = playerRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("No such player in the system"));

        switch (request.getStatToUpdate()){
            case GOALS -> player.setGoals(player.getGoals()+1);
            case ASSISTS -> player.setAssists(player.getAssists()+1);
            case YELLOWS -> player.setYellowCards(player.getYellowCards()+1);
            case REDS -> player.setRedCards(player.getRedCards()+1);
        }

        return new PlayerResponseDTO(player);
    }

    public void deletePlayer(String uuid) {
        Player player = playerRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("No such player in the system"));
        playerRepository.delete(player);
    }
}
