package org.iesch.TuerceBotas.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.PaymentMethod;
import org.iesch.TuerceBotas.model.Enums.PaymentState;
import org.iesch.TuerceBotas.model.MemberEntities.Payment;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponseDTO {

    private UUID uuid;
    private String concept;
    private Double amount;
    private PaymentMethod paymentMethod;
    private LocalDateTime paymentDate;
    private PaymentState paymentState;
    private UUID passUuid;

    public PaymentResponseDTO(Payment payment){
        this.uuid = payment.getUuid();
        this.concept = payment.getConcept();
        this.amount = payment.getAmount();
        this.paymentMethod = payment.getPaymentMethod();
        this.paymentDate = payment.getPaymentDate();
        this.paymentState = payment.getPaymentState();
        this.passUuid = payment.getPass().getUuid();
    }
}
