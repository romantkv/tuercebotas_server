package org.iesch.TuerceBotas.controller;

import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.BuyPassRequestDTO;
import org.iesch.TuerceBotas.dto.requests.ChargeNewUseRequestDTO;
import org.iesch.TuerceBotas.dto.requests.RechargeRequestDTO;
import org.iesch.TuerceBotas.dto.responses.PassResponseDTO;
import org.iesch.TuerceBotas.dto.responses.PaymentResponseDTO;
import org.iesch.TuerceBotas.service.PassService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/passes")
@RequiredArgsConstructor
public class PassController {

    private final PassService passService;

    @PostMapping("buyPass")
    public ResponseEntity<PassResponseDTO> buyPass(@AuthenticationPrincipal String uuid, @RequestBody BuyPassRequestDTO request){
        PassResponseDTO response = passService.registerPass(uuid, request);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    @PostMapping("{cardNumber}/charge")
    public ResponseEntity<PaymentResponseDTO> chargePass(@PathVariable String cardNumber, @RequestBody ChargeNewUseRequestDTO request){
        PaymentResponseDTO response = passService.chargeNewUse(cardNumber, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PatchMapping("{passUuid}/recharge")
    public ResponseEntity<PassResponseDTO> rechargePass(@PathVariable String passUuid, @RequestBody RechargeRequestDTO request){
        PassResponseDTO response = passService.rechargePass(passUuid, request);
        return ResponseEntity.ok(response);
    }

}
