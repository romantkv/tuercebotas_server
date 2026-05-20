package org.iesch.TuerceBotas.dto.requests.matchDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.MatchStatus;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MatchUpdateDTO {

    private LocalDate matchDate;
    private LocalTime matchTime;
    private MatchStatus matchStatus;
}
