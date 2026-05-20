package org.iesch.TuerceBotas.dto.requests.passDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.PassState;
import org.iesch.TuerceBotas.model.Enums.PassZone;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PassUpdateRequestDTO {

    private PassZone zone;
    private String seat;
    private LocalDate endDate;
    private PassState passState;
}
