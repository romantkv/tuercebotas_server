package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.SponsorEntities.Sponsor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SponsorRepository extends JpaRepository<Sponsor, Long> {

    Optional<Sponsor> findByUuid(UUID uuid);
}
