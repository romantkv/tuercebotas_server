package org.iesch.TuerceBotas.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.iesch.TuerceBotas.dto.LoginRequestDTO;
import org.iesch.TuerceBotas.dto.MemberResponseDTO;
import org.iesch.TuerceBotas.exceptions.LoginFailedException;
import org.iesch.TuerceBotas.service.MemberService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
@Slf4j
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/login")
    public ResponseEntity<MemberResponseDTO> loginMember(@RequestBody LoginRequestDTO request){
            MemberResponseDTO responseDTO = new MemberResponseDTO(memberService.memberLogin(request.getDni(), request.getPasswd()));
            return ResponseEntity.ok(responseDTO);
    }

}
