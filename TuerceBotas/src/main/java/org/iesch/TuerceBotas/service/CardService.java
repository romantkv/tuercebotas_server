package org.iesch.TuerceBotas.service;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.CardReportRequestDTO;
import org.iesch.TuerceBotas.dto.requests.CardUpdateDTO;
import org.iesch.TuerceBotas.dto.responses.CardResponseDTO;
import org.iesch.TuerceBotas.exceptions.ResourceNotFoundException;
import org.iesch.TuerceBotas.model.Enums.CardState;
import org.iesch.TuerceBotas.model.MemberEntities.Card;
import org.iesch.TuerceBotas.repository.CardRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;

    public CardResponseDTO getMyCard(String uuid){
        Card card = cardRepository.findByMember_Uuid(UUID.fromString(uuid)).orElseThrow(() ->
                new ResourceNotFoundException("Couldn't find member associated with card"));
        return new CardResponseDTO(card);
    }

    @Transactional
    public CardResponseDTO patchCardState(String uuid, @Valid CardReportRequestDTO request) {
        Card card = cardRepository.findByMember_Uuid(UUID.fromString(uuid)).orElseThrow(() ->
                new ResourceNotFoundException("Couldn't find member associated with card"));

        card.setCardState(CardState.valueOf(request.getCardState()));

        return new CardResponseDTO(card);
    }

    public List<CardResponseDTO> getReportedCards() {
        List<CardState> states = new ArrayList<>();
        states.add(CardState.LOST);
        states.add(CardState.STOLEN);
        List<Card> cards = cardRepository.findAllByCardStateIn(states);
        return cards.stream().map(CardResponseDTO::new).toList();
    }

    @Transactional
    public CardResponseDTO renewCard(String uuid) {
        Card card = cardRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(() ->
                new ResourceNotFoundException("Couldn't find member associated with card"));
        card.setExpirationDate(LocalDate.now().plusYears(1));
        return new CardResponseDTO(card);
    }

    @Transactional
    public CardResponseDTO updateCard(String uuid, CardUpdateDTO request) {
        Card card = cardRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(() ->
                new ResourceNotFoundException("Couldn't find member associated with card"));
        card.setCardState(request.getCardState() != null ? request.getCardState() : card.getCardState());
        card.setExpirationDate(request.getExpirationDate() != null ? request.getExpirationDate() : card.getExpirationDate());

        return new CardResponseDTO(card);
    }

    public CardResponseDTO getUsersCard(String uuid) {
        Card card = cardRepository.findByMember_Uuid(UUID.fromString(uuid)).orElseThrow(() ->
                new ResourceNotFoundException("Couldn't find member associated with card"));

        return new CardResponseDTO(card);
    }
}
