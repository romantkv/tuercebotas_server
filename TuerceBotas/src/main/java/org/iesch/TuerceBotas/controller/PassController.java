package org.iesch.TuerceBotas.controller;

import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.BuyPassRequestDTO;
import org.iesch.TuerceBotas.dto.responses.PassResponseDTO;
import org.iesch.TuerceBotas.service.PassService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/passes")
@RequiredArgsConstructor
public class PassController {

    private final PassService passService;

    @PostMapping("buyPass")
    public ResponseEntity<PassResponseDTO> buyPass(@AuthenticationPrincipal String uuid, @RequestBody BuyPassRequestDTO request){
        PassResponseDTO response = passService.registerPass(uuid, request);
        return ResponseEntity.ok(response);
    }
}
