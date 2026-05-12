package org.iesch.TuerceBotas.dto.responses;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.SponsorEntities.Contract;
import org.iesch.TuerceBotas.model.SponsorEntities.Sponsor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SponsorResponseDTO {

    private UUID uuid;

    private String nif;
    private String name;

    private String phoneNumber;
    private String address;
    private String email;

    private String sector;
    private String contact;

    private List<ContractResponseDTO> contracts;

    public SponsorResponseDTO(Sponsor sponsor){
        this.uuid = sponsor.getUuid();
        this.nif = sponsor.getNif();
        this.name = sponsor.getName();
        this.phoneNumber = sponsor.getPhoneNumber();
        this.address = sponsor.getAddress();
        this.email = sponsor.getEmail();
        this.sector = sponsor.getSector();
        this.contact = sponsor.getContact();
        this.contracts = sponsor.getContracts().stream().map(ContractResponseDTO::new).toList();
    }

}
