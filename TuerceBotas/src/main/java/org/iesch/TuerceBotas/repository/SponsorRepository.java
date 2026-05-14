package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.SponsorEntities.Sponsor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface SponsorRepository extends JpaRepository<Sponsor, Long> {

    Optional<Sponsor> findByUuid(UUID uuid);

    @Query("SELECT COUNT(DISTINCT s) FROM Sponsor s JOIN s.contracts c WHERE c.contractState = ACTIVE")
    Integer findSumActiveSponsors();
}
