package org.iesch.TuerceBotas.dto.requests.passDTOs;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.PassType;
import org.iesch.TuerceBotas.model.Enums.PassZone;
import org.iesch.TuerceBotas.model.Enums.PaymentMethod;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BuyPassRequestDTO {

    @NotNull(message = "El tipo de pase es obligatorio")
    private PassType passType;

    @NotNull(message = "La zona es obligatoria")
    private PassZone zone;

    private String seat;

    @NotNull(message = "El método de pago es obligatorio")
    private PaymentMethod paymentMethod;

    private String paymentToken;
}
