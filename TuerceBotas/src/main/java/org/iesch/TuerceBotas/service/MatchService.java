package org.iesch.TuerceBotas.service;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.matchDTOs.MatchUpdateDTO;
import org.iesch.TuerceBotas.dto.requests.matchDTOs.NewMatchRequestDTO;
import org.iesch.TuerceBotas.dto.requests.teamDTOs.StandingsUpdateDTO;
import org.iesch.TuerceBotas.dto.responses.MatchResponseDTO;

import org.iesch.TuerceBotas.exceptions.BusinessException;
import org.iesch.TuerceBotas.exceptions.ResourceNotFoundException;
import org.iesch.TuerceBotas.model.Enums.MatchStatus;
import org.iesch.TuerceBotas.model.GameEntities.Match;
import org.iesch.TuerceBotas.model.GameEntities.Team;
import org.iesch.TuerceBotas.repository.MatchRepository;
import org.iesch.TuerceBotas.repository.TeamRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MatchService {

    private final MatchRepository matchRepository;
    private final TeamRepository teamRepository;
    private final TeamService teamService;

    public MatchResponseDTO createMatch(@Valid NewMatchRequestDTO request) {
        Team team = teamRepository.findByUuid(UUID.fromString(request.getOtherTeamUuid())).orElseThrow(()->
                new ResourceNotFoundException("No such team in the system"));

        Match newMatch = Match.builder()
                .matchDate(request.getMatchDate())
                .matchTime(request.getMatchTime())
                .matchType(request.getMatchType())
                .localMatch(request.getLocalMatch())
                .otherTeam(team)
                .matchStatus(MatchStatus.SCHEDULED).build();

        return new MatchResponseDTO(matchRepository.save(newMatch));
    }

    public List<MatchResponseDTO> getAllMatches() {
        List<Match> matches = matchRepository.findAll();

        return matches.stream().map(MatchResponseDTO::new).toList();
    }

    public MatchResponseDTO getOneMatch(String uuid) {
        Match match = matchRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("No such match in the system"));

        return new MatchResponseDTO(match);
    }

    @Transactional
    public MatchResponseDTO startMatch() {
        if (matchRepository.existsByMatchStatus(MatchStatus.IN_PLAY)){
            throw new BusinessException("Cant start match, already one in play");
        }

        Match match = matchRepository.findByMatchDate(LocalDate.now()).orElseThrow(()->
                new ResourceNotFoundException("No match scheduled for today"));

        if (match.getOtherTeam() == null){
            throw new BusinessException("There is no other team configured in this match");
        }

        if (match.getMatchStatus() == MatchStatus.FINISHED){
            throw new BusinessException("Cant restart an already finished match");
        }

        match.setMatchStatus(MatchStatus.IN_PLAY);
        match.setHomeGoals(0);
        match.setAwayGoals(0);

        return new MatchResponseDTO(match);
    }

    @Transactional
    public MatchResponseDTO homeGoalScored() {
        Match match = matchRepository.findByMatchStatus(MatchStatus.IN_PLAY).orElseThrow(()->
                new ResourceNotFoundException("There is no game in play right now"));

        match.setHomeGoals(match.getHomeGoals()+1);

        return new MatchResponseDTO(match);
    }

    @Transactional
    public MatchResponseDTO awayGoalScored() {
        Match match = matchRepository.findByMatchStatus(MatchStatus.IN_PLAY).orElseThrow(()->
                new ResourceNotFoundException("There is no game in play right now"));

        match.setAwayGoals(match.getAwayGoals()+1);

        return new MatchResponseDTO(match);
    }

    @Transactional
    public MatchResponseDTO endGame(){
        Match match = matchRepository.findByMatchStatus(MatchStatus.IN_PLAY).orElseThrow(()->
                new ResourceNotFoundException("There is no game in play right now"));

        Team ourTeam = teamRepository.findByIsMyTeamTrue().orElseThrow(()->
                new BusinessException("There is no team marked as our team"));

        Team opponentTeam = match.getOtherTeam();

        match.setMatchStatus(MatchStatus.FINISHED);

        Integer ourGoals = match.getLocalMatch() ? match.getHomeGoals() : match.getAwayGoals();
        Integer opponentGoals = match.getLocalMatch() ? match.getAwayGoals() : match.getHomeGoals();

        int ourPoints;
        int opponentPoints;
        if (ourGoals > opponentGoals){
            ourPoints = 3;
            opponentPoints = 0;
        } else if (opponentGoals > ourGoals) {
            ourPoints = 0;
            opponentPoints = 3;
        } else {
            ourPoints = 1;
            opponentPoints = 1;
        }
        StandingsUpdateDTO ourUpdate = new StandingsUpdateDTO(ourPoints,ourGoals,opponentGoals);
        teamService.updateTeamStandings(ourTeam.getUuid(), ourUpdate);
        StandingsUpdateDTO opponentUpdate = new StandingsUpdateDTO(opponentPoints,opponentGoals,ourGoals);
        teamService.updateTeamStandings(opponentTeam.getUuid(), opponentUpdate);

        return new MatchResponseDTO(match);
    }

    @Transactional
    public MatchResponseDTO updateMatch(String uuid, MatchUpdateDTO request) {
        Match match = matchRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("No such match in the system"));

        match.setMatchDate(request.getMatchDate() != null ? request.getMatchDate() : match.getMatchDate());
        match.setMatchTime(request.getMatchTime() != null ? request.getMatchTime() : match.getMatchTime());
        match.setMatchStatus(request.getMatchStatus() != null ? request.getMatchStatus() : match.getMatchStatus());

        return new MatchResponseDTO(match);
    }
}
