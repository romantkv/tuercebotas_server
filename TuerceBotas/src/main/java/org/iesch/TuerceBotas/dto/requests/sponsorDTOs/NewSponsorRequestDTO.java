package org.iesch.TuerceBotas.dto.requests.sponsorDTOs;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.contractDTOs.NewContractRequestDTO;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewSponsorRequestDTO {

    @NotBlank
    private String nif;

    @NotBlank
    private String name;

    private String phoneNumber;
    private String address;

    @NotBlank
    private String email;

    private String sector;
    private String contact;

    private NewContractRequestDTO contractRequest;
}
