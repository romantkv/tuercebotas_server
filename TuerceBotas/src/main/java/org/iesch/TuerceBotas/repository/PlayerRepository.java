package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.GameEntities.Player;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PlayerRepository extends JpaRepository<Player,Long> {

    Optional<Player> findByUuid(UUID uuid);

}
