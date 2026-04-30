package org.iesch.TuerceBotas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.LoginRequestDTO;
import org.iesch.TuerceBotas.dto.MemberRegistrationDTO;
import org.iesch.TuerceBotas.dto.MemberResponseDTO;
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
    public ResponseEntity<MemberResponseDTO> loginMember(@Valid @RequestBody LoginRequestDTO request){
        MemberResponseDTO response = memberService.memberLogin(request.getDni(),request.getPasswd());
        return ResponseEntity.ok(response);
    }


    @PostMapping("/register")
    public ResponseEntity<MemberResponseDTO> registerMember(@Valid @RequestBody MemberRegistrationDTO request){
        MemberResponseDTO response = memberService.memberRegistration(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}
