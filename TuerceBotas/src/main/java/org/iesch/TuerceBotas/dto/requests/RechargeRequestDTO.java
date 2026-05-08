package org.iesch.TuerceBotas.dto.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.PaymentMethod;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RechargeRequestDTO {

    @NotBlank
    private int numberUses;

    @NotBlank
    private PaymentMethod paymentMethod;

    private String paymentToken;

}
