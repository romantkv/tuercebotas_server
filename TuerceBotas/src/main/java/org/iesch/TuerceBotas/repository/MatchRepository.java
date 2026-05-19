package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.Enums.MatchStatus;
import org.iesch.TuerceBotas.model.GameEntities.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MatchRepository extends JpaRepository<Match,Long> {

    Optional<Match> findByUuid(UUID uuid);

    Optional<Match> findByMatchDate(LocalDate matchDate);

    Optional<Match> findByMatchStatus(MatchStatus matchStatus);

    Boolean existsByMatchStatus(MatchStatus matchStatus);

}
