package org.iesch.TuerceBotas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.CardReportRequestDTO;
import org.iesch.TuerceBotas.dto.requests.CardUpdateDTO;
import org.iesch.TuerceBotas.dto.responses.CardResponseDTO;
import org.iesch.TuerceBotas.model.MemberEntities.Card;
import org.iesch.TuerceBotas.service.CardService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/card")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    @GetMapping("me")
    public ResponseEntity<CardResponseDTO> getMyCard(@AuthenticationPrincipal String uuid){
        CardResponseDTO response = cardService.getMyCard(uuid);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("me/report")
    public ResponseEntity<CardResponseDTO> reportMyCard(@AuthenticationPrincipal String uuid, @Valid @RequestBody CardReportRequestDTO request){
        CardResponseDTO response = cardService.patchCardState(uuid, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("issues")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<List<CardResponseDTO>> getIssuedCards(){
        List<CardResponseDTO> response = cardService.getReportedCards();
        return ResponseEntity.ok(response);
    }

    @GetMapping("user/{userUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<CardResponseDTO> getUsersCard(@PathVariable String userUuid){
        CardResponseDTO response = cardService.getUsersCard(userUuid);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("{cardUuid}/renew")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<CardResponseDTO> renewCard(@PathVariable String cardUuid){
        CardResponseDTO response = cardService.renewCard(cardUuid);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("{cardUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<CardResponseDTO> patchCard(@PathVariable String cardUuid, @RequestBody CardUpdateDTO request){
        CardResponseDTO response = cardService.updateCard(cardUuid, request);
        return ResponseEntity.ok(response);
    }


}
