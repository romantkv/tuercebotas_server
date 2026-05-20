package org.iesch.TuerceBotas.dto.requests.cardDTOs;

import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CardReportRequestDTO {
    @Pattern(regexp = "^(LOST|STOLEN)$", message = "El estado debe ser exactamente LOST o STOLEN")
    private String cardState;
}
