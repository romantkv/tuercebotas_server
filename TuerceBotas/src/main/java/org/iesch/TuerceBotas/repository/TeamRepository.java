package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.GameEntities.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TeamRepository extends JpaRepository<Team,Long> {


    @Query("SELECT t FROM Team t ORDER BY t.points DESC, (t.goalsScored - t.goalsReceived) DESC")
    List<Team> getClassification();

    Optional<Team> findByUuid(UUID uuid);

    Optional<Team> findByName(String name);

    Optional<Team> findByIsMyTeamTrue();

}
