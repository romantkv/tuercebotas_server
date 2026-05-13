package org.iesch.TuerceBotas.dto.requests;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.BenefitType;
import org.iesch.TuerceBotas.model.Enums.SponsorshipType;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewContractRequestDTO {

    @NotNull
    private LocalDate startDate;
    @NotNull
    private LocalDate endDate;

    @NotNull
    private Double paymentAmount;

    @NotNull
    private SponsorshipType sponsorshipType;

    private BenefitType benefit;
}
