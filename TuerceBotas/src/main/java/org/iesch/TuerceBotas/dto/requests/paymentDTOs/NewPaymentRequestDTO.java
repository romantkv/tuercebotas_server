package org.iesch.TuerceBotas.dto.requests.paymentDTOs;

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
public class NewPaymentRequestDTO {

    @NotBlank(message = "Concept cant be empty")
    private String concept;
    @NotNull
    private Double amount;
    @NotNull
    private PaymentMethod paymentMethod;

    private String paymentToken;

}
