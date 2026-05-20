package org.iesch.TuerceBotas.dto.requests.playerDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.Stats;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlayerStatusUpdateDTO {
    private Stats statToUpdate;
}
