package org.iesch.TuerceBotas.dto.requests.cardDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.CardState;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CardUpdateDTO {
    private CardState cardState;
    private LocalDate expirationDate;
}
