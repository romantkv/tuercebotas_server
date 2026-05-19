package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.GameEntities.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamRepository extends JpaRepository<Team,Long> {


    @Query("SELECT t FROM Team t ORDER BY t.points DESC, (t.goalsScored - t.goalsReceived) DESC")
    List<Team> getClassification();

}
