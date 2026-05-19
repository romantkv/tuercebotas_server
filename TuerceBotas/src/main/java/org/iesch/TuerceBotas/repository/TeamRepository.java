package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.GameEntities.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamRepository extends JpaRepository<Team,Long> {
}
