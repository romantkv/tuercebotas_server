package org.iesch.TuerceBotas.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.CardState;
import org.iesch.TuerceBotas.model.MemberEntities.Card;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CardResponseDTO {

    private UUID uuid;
    private String cardNumber;
    private CardState cardState;
    private LocalDate creationDate;
    private LocalDate expirationDate;
    private UUID memberUuid;

    public CardResponseDTO(Card card){
        this.uuid = card.getUuid();
        this.cardNumber = card.getCardNumber();
        this.cardState = card.getCardState();
        this.creationDate = card.getCreationDate();
        this.expirationDate = card.getExpirationDate();
        this.memberUuid = card.getMember().getUuid();
    }
}
