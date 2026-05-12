package org.iesch.TuerceBotas.dto.responses;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.BenefitType;
import org.iesch.TuerceBotas.model.Enums.ContractState;
import org.iesch.TuerceBotas.model.Enums.SponsorshipType;
import org.iesch.TuerceBotas.model.SponsorEntities.Contract;
import org.iesch.TuerceBotas.model.SponsorEntities.Sponsor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ContractResponseDTO {

    private UUID uuid = UUID.randomUUID();

    private LocalDate startDate;
    private LocalDate endDate;

    private Double paymentAmount;

    private ContractState contractState;
    private SponsorshipType sponsorshipType;
    private BenefitType benefit;

    private UUID sponsorUuid;

    public ContractResponseDTO(Contract contract){
        this.uuid = contract.getUuid();
        this.startDate = contract.getStartDate();
        this.endDate = contract.getEndDate();
        this.paymentAmount = contract.getPaymentAmount();
        this.contractState = contract.getContractState();
        this.sponsorshipType = contract.getSponsorshipType();
        this.benefit = contract.getBenefit();

        this.sponsorUuid = contract.getSponsor().getUuid();
    }
}
