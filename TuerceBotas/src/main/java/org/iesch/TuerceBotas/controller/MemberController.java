package org.iesch.TuerceBotas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.LoginRequestDTO;
import org.iesch.TuerceBotas.dto.responses.AuthResponseDTO;
import org.iesch.TuerceBotas.dto.MemberRegistrationDTO;
import org.iesch.TuerceBotas.dto.responses.MemberResponseDTO;
import org.iesch.TuerceBotas.service.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> loginMember(@Valid @RequestBody LoginRequestDTO request){
        AuthResponseDTO response = memberService.memberLogin(request.getDni(),request.getPasswd());
        return ResponseEntity.ok(response);
    }


    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> registerMember(@Valid @RequestBody MemberRegistrationDTO request){
        AuthResponseDTO response = memberService.memberRegistration(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
