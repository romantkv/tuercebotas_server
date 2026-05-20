package org.iesch.TuerceBotas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.sponsorDTOs.NewSponsorRequestDTO;
import org.iesch.TuerceBotas.dto.requests.sponsorDTOs.SponsorUpdateDTO;
import org.iesch.TuerceBotas.dto.responses.SponsorResponseDTO;
import org.iesch.TuerceBotas.service.SponsorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/sponsors")
@RequiredArgsConstructor
public class SponsorController {

    private final SponsorService sponsorService;

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<SponsorResponseDTO> createSponsor(@RequestBody @Valid NewSponsorRequestDTO request){
        SponsorResponseDTO response = sponsorService.createSponsor(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<List<SponsorResponseDTO>> getAllSponsors(){
        List<SponsorResponseDTO>  response = sponsorService.getAllSponsors();
        return ResponseEntity.ok(response);
    }

    @GetMapping("{sponsorUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<SponsorResponseDTO> getSponsor(@PathVariable String sponsorUuid){
        SponsorResponseDTO response = sponsorService.getOne(sponsorUuid);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("{sponsorUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<SponsorResponseDTO> updateSponsor(@PathVariable String sponsorUuid, @RequestBody SponsorUpdateDTO request){
        SponsorResponseDTO response = sponsorService.updateSponsor(sponsorUuid,request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("number")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<Integer> getCountActiveSponsors(){
        Integer response = sponsorService.getActiveSponsors();
        return ResponseEntity.ok(response);
    }


}
