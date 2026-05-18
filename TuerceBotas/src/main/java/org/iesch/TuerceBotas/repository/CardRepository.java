package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.Enums.CardState;
import org.iesch.TuerceBotas.model.MemberEntities.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Repository
public interface CardRepository extends JpaRepository<Card,Long> {

    Optional<Card> findByUuid(UUID uuid);

    Optional<Card> findByCardNumber(String cardNumber);

    Optional<Card> findByMember_Uuid(UUID uuid);

    List<Card> findAllByCardStateIn(Collection<CardState> cardStates);

    List<Card> findByCardStateAndExpirationDateBefore(CardState state, LocalDate date);

}
