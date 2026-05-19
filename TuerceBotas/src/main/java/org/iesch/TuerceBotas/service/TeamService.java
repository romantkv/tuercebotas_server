package org.iesch.TuerceBotas.service;

import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.model.GameEntities.Team;
import org.iesch.TuerceBotas.repository.TeamRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;

    public ResponseEntity<List<Team>> getClassification() {

    }
}
