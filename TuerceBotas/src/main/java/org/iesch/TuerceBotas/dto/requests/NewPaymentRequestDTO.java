package org.iesch.TuerceBotas.dto.requests;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.PaymentMethod;
import org.iesch.TuerceBotas.model.Enums.PaymentState;

import java.time.LocalDateTime;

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
