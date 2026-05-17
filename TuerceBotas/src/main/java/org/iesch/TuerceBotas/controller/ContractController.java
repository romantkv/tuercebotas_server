package org.iesch.TuerceBotas.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.ContractUpdateDTO;
import org.iesch.TuerceBotas.dto.requests.NewContractRequestDTO;
import org.iesch.TuerceBotas.dto.responses.ContractResponseDTO;
import org.iesch.TuerceBotas.service.ContractService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("api/contracts")
@RequiredArgsConstructor
public class ContractController {

    private final ContractService contractService;

    @PostMapping("sponsor/{sponsorUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<ContractResponseDTO> createNewContract(@PathVariable String sponsorUuid, @RequestBody @Valid NewContractRequestDTO request){
        ContractResponseDTO response = contractService.createNewContract(sponsorUuid,request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("sponsor/{sponsorUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<List<ContractResponseDTO>> getContracts(@PathVariable String sponsorUuid){
        List<ContractResponseDTO> response = contractService.getContracts(sponsorUuid);
        return ResponseEntity.ok(response);
    }


    @GetMapping("{contractUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<ContractResponseDTO> getOneContract(@PathVariable String contractUuid){
        ContractResponseDTO response = contractService.getOneContract(contractUuid);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("{contractUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<ContractResponseDTO> updateContract(@PathVariable String contractUuid, @RequestBody ContractUpdateDTO request){
        ContractResponseDTO response = contractService.updateContract(contractUuid, request);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("{contractUuid}/deactivate")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<ContractResponseDTO> updateContract(@PathVariable String contractUuid){
        ContractResponseDTO response = contractService.deactivateContract(contractUuid);
        return ResponseEntity.ok(response);
    }

    @GetMapping("totals")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<Double> getTotalEarnings(){
        Double response = contractService.getTotalEarnings();
        return ResponseEntity.ok(response);
    }

    @GetMapping("totals/{sponsorUuid}")
    @PreAuthorize("hasRole('ROLE_ADMINISTRATOR')")
    public ResponseEntity<Double> getTotalEarnings(@PathVariable String sponsorUuid){
        Double response = contractService.getSponsorEarnings(sponsorUuid);
        return ResponseEntity.ok(response);
    }

}
