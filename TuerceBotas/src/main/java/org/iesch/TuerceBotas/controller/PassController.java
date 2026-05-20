package org.iesch.TuerceBotas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.passDTOs.BuyPassRequestDTO;
import org.iesch.TuerceBotas.dto.requests.passDTOs.PassUpdateRequestDTO;
import org.iesch.TuerceBotas.dto.requests.passDTOs.RechargeRequestDTO;
import org.iesch.TuerceBotas.dto.responses.PassResponseDTO;
import org.iesch.TuerceBotas.dto.responses.PaymentResponseDTO;
import org.iesch.TuerceBotas.service.PassService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/passes")
@RequiredArgsConstructor
public class PassController {

    private final PassService passService;

    @PostMapping("buy")
    public ResponseEntity<PassResponseDTO> buyPass(@AuthenticationPrincipal String uuid, @RequestBody @Valid BuyPassRequestDTO request){
        PassResponseDTO response = passService.registerPass(uuid, request);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    @PostMapping("{cardNumber}/charge")
    public ResponseEntity<PaymentResponseDTO> chargePass(@PathVariable String cardNumber){
        PaymentResponseDTO response = passService.chargeNewUse(cardNumber);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PatchMapping("{passUuid}/recharge")
    public ResponseEntity<PassResponseDTO> rechargePass(@PathVariable String passUuid, @RequestBody @Valid RechargeRequestDTO request){
        PassResponseDTO response = passService.rechargePass(passUuid, request);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("{passUuid}/consume")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<PassResponseDTO> consumeAccess(@PathVariable String passUuid){
        PassResponseDTO response = passService.consumeAccess(passUuid);
        return ResponseEntity.ok(response);
    }

    @GetMapping("get/{passUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<PassResponseDTO> getPass(@PathVariable String passUuid){
        PassResponseDTO response = passService.getPass(passUuid);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("patch/{passUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<PassResponseDTO> patchPass(@PathVariable String passUuid, @RequestBody PassUpdateRequestDTO request){
        PassResponseDTO response = passService.updatePass(passUuid, request);
        return ResponseEntity.ok(response);
    }


    @GetMapping("user/{userUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<List<PassResponseDTO>> getUserPasses(@PathVariable String userUuid){
        List<PassResponseDTO> response = passService.getUserPasses(userUuid);
        return ResponseEntity.ok(response);
    }


    @GetMapping("me")
    public ResponseEntity<List<PassResponseDTO>> getMyPasses(@AuthenticationPrincipal String uuid){
        List<PassResponseDTO> response = passService.getUserPasses(uuid);
        return ResponseEntity.ok(response);
    }
}
