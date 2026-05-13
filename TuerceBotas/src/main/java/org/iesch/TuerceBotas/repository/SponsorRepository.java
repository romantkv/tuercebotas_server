package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.SponsorEntities.Sponsor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface SponsorRepository extends JpaRepository<Sponsor, Long> {

    Optional<Sponsor> findByUuid(UUID uuid);
}
