package org.iesch.TuerceBotas.dto.requests.contractDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.BenefitType;
import org.iesch.TuerceBotas.model.Enums.ContractState;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContractUpdateDTO {

    private ContractState contractState;
    private BenefitType benefit;
    private LocalDate endDate;
}
