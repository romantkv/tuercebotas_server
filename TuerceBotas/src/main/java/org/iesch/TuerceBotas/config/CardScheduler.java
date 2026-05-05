package org.iesch.TuerceBotas.config;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.CardState;
import org.iesch.TuerceBotas.model.MemberEntities.Card;
import org.iesch.TuerceBotas.repository.CardRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class CardScheduler {

    private final CardRepository cardRepository;

    @Scheduled(cron = "0 0 3 * * *")
    @Transactional
    public void expireOldCards(){
        LocalDate today = LocalDate.now();

        List<Card> expiredCards = cardRepository.findByCardStateAndExpirationDateBefore(CardState.ACTIVE, today);

        if (expiredCards.isEmpty()){
            return;
        }

        for(Card card : expiredCards){
            card.setCardState(CardState.EXPIRED);
        }
    }

}
