package org.iesch.TuerceBotas.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.PassState;
import org.iesch.TuerceBotas.model.Enums.PassType;
import org.iesch.TuerceBotas.model.Enums.PassZone;
import org.iesch.TuerceBotas.model.MemberEntities.Pass;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PassResponseDTO {

    private UUID uuid;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double price;
    private Integer usesLeft;
    private PassZone zone;
    private String seat;
    private PassType passType;
    private PassState passState;

    private UUID memberUuid;
    private List<PaymentResponseDTO> payments;

    public PassResponseDTO(Pass pass){
        this.uuid = pass.getUuid();
        this.startDate = pass.getStartDate();
        this.endDate = pass.getEndDate();
        this.price = pass.getPrice();
        this.usesLeft = pass.getUsesLeft();
        this.zone = pass.getZone();
        this.seat = pass.getSeat();
        this.passType = pass.getPassType();
        this.passState = pass.getPassState();

        this.memberUuid = pass.getMember().getUuid();
        this.payments = pass.getPayments().stream().map(PaymentResponseDTO::new).toList();
    }

}
