package org.iesch.TuerceBotas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.memberDTOs.*;
import org.iesch.TuerceBotas.dto.responses.AuthResponseDTO;
import org.iesch.TuerceBotas.dto.responses.MemberResponseDTO;
import org.iesch.TuerceBotas.service.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping("login")
    public ResponseEntity<AuthResponseDTO> loginMember(@Valid @RequestBody LoginRequestDTO request){
        AuthResponseDTO response = memberService.memberLogin(request.getDni(),request.getPasswd());
        return ResponseEntity.ok(response);
    }


    @PostMapping("register")
    public ResponseEntity<AuthResponseDTO> registerMember(@Valid @RequestBody MemberRegistrationDTO request){
        AuthResponseDTO response = memberService.memberRegistration(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("me")
    public ResponseEntity<MemberResponseDTO> getMyProfile(@AuthenticationPrincipal String uuid){
        MemberResponseDTO response = memberService.getMyProfile(uuid);
        return ResponseEntity.ok(response);
    }

    @GetMapping("{cardNumber}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<MemberResponseDTO> getMemberByDni(@PathVariable String cardNumber){
        MemberResponseDTO response = memberService.getMember(cardNumber);
        return ResponseEntity.ok(response);
    }

    @GetMapping()
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<List<MemberResponseDTO>> getAllMembers(){
        List<MemberResponseDTO> list = memberService.getAllMembers();
        return ResponseEntity.ok(list);
    }

    @PatchMapping("me/password")
    public ResponseEntity<MemberResponseDTO> changeMyPassword(@Valid @RequestBody ChangePasswdRequestDTO request, @AuthenticationPrincipal String uuid){
        MemberResponseDTO response = memberService.updateMyPasswd(uuid,request);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("me")
    public ResponseEntity<MemberResponseDTO> updateMyData(@RequestBody MemberUpdateDTO request, @AuthenticationPrincipal String uuid){
        MemberResponseDTO updatedMember = memberService.updateMyData(uuid, request);
        return ResponseEntity.ok(updatedMember);
    }

    @PatchMapping("{uuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<MemberResponseDTO> updateMemberData(@RequestBody AdminMemberUpdateDTO request, @PathVariable String uuid){
        MemberResponseDTO updatedMember = memberService.updateMemberData(uuid,request);
        return ResponseEntity.ok(updatedMember);
    }

    @PatchMapping("{uuid}/deactivate")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<MemberResponseDTO> deactivateMember(@PathVariable String uuid){
        MemberResponseDTO deactivatedMember = memberService.deactivateMember(uuid);
        return ResponseEntity.ok(deactivatedMember);
    }

    @GetMapping("sum")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<Integer> sumMembers(){
        Integer deactivatedMember = memberService.countMembers();
        return ResponseEntity.ok(deactivatedMember);
    }

}
