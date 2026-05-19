package org.iesch.TuerceBotas.dto.requests;

import jakarta.validation.constraints.Min;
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

    @Min(value = 1, message = "In order to recharge, you need to request minimum 1 use")
    private int numberUses;

    @NotNull
    private PaymentMethod paymentMethod;

    private String paymentToken;

}
