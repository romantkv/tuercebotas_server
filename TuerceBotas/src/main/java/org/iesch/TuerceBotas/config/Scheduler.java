package org.iesch.TuerceBotas.config;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.CardState;
import org.iesch.TuerceBotas.model.Enums.ContractState;
import org.iesch.TuerceBotas.model.Enums.PassState;
import org.iesch.TuerceBotas.model.MemberEntities.Card;
import org.iesch.TuerceBotas.model.MemberEntities.Pass;
import org.iesch.TuerceBotas.model.SponsorEntities.Contract;
import org.iesch.TuerceBotas.repository.CardRepository;
import org.iesch.TuerceBotas.repository.ContractRepository;
import org.iesch.TuerceBotas.repository.PassRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class Scheduler {

    private final CardRepository cardRepository;
    private final PassRepository passRepository;
    private final ContractRepository contractRepository;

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

    @Scheduled(cron = "0 0 3 * * *")
    @Transactional
    public void expireOldPasses(){
        LocalDate today = LocalDate.now();

        List<Pass> expiredPasses = passRepository.findByPassStateAndEndDateBefore(PassState.ACTIVE,today);

        if (expiredPasses.isEmpty()){
            return;
        }

        for (Pass pass : expiredPasses){
            pass.setPassState(PassState.EXPIRED);
        }
    }

    @Scheduled(cron = "0 0 3 * * *")
    @Transactional
    public void expireOldContracts(){
        LocalDate today = LocalDate.now();

        List<Contract> expiredContracts = contractRepository.findByContractStateAndEndDateBefore(ContractState.ACTIVE,today);

        if (expiredContracts.isEmpty()){
            return;
        }

        for (Contract contract : expiredContracts){
            contract.setContractState(ContractState.INACTIVE);
        }
    }

}
