package com.sportops.lineup.service;

import com.sportops.athlete.domain.Athlete;
import com.sportops.athlete.repository.AthleteRepository;
import com.sportops.lineup.domain.Lineup;
import com.sportops.lineup.dto.LineupRequest;
import com.sportops.lineup.dto.LineupResponse;
import com.sportops.lineup.repository.LineupRepository;
import com.sportops.shared.exception.BusinessException;
import com.sportops.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LineupService {

    private final LineupRepository lineupRepository;
    private final AthleteRepository athleteRepository;

    @Transactional
    public LineupResponse create(LineupRequest request) {
        Set<Athlete> athletes = new HashSet<>();

        if (request.athleteIds() != null && !request.athleteIds().isEmpty()) {
            for (UUID athleteId : request.athleteIds()) {
                Athlete athlete = athleteRepository.findById(athleteId)
                        .orElseThrow(() -> new ResourceNotFoundException("Athlete not found: " + athleteId));

                if (!athlete.getActive()) {
                    throw new BusinessException("Athlete is not active: " + athlete.getName());
                }

                athletes.add(athlete);
            }
        }

        Lineup lineup = Lineup.builder()
                .title(request.title())
                .matchDate(request.matchDate())
                .opponent(request.opponent())
                .location(request.location())
                .athletes(athletes)
                .build();

        return LineupResponse.from(lineupRepository.save(lineup));
    }

    @Transactional(readOnly = true)
    public Page<LineupResponse> findAll(Pageable pageable) {
        return lineupRepository.findByActiveTrue(pageable)
                .map(LineupResponse::from);
    }

    @Transactional(readOnly = true)
    public LineupResponse findById(UUID id) {
        return lineupRepository.findById(id)
                .map(LineupResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Lineup not found: " + id));
    }

    @Transactional
    public LineupResponse update(UUID id, LineupRequest request) {
        Lineup lineup = lineupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lineup not found: " + id));

        Set<Athlete> athletes = new HashSet<>();

        if (request.athleteIds() != null && !request.athleteIds().isEmpty()) {
            for (UUID athleteId : request.athleteIds()) {
                Athlete athlete = athleteRepository.findById(athleteId)
                        .orElseThrow(() -> new ResourceNotFoundException("Athlete not found: " + athleteId));

                if (!athlete.getActive()) {
                    throw new BusinessException("Athlete is not active: " + athlete.getName());
                }

                athletes.add(athlete);
            }
        }

        lineup.setTitle(request.title());
        lineup.setMatchDate(request.matchDate());
        lineup.setOpponent(request.opponent());
        lineup.setLocation(request.location());
        lineup.setAthletes(athletes);

        return LineupResponse.from(lineupRepository.save(lineup));
    }

    @Transactional
    public void cancel(UUID id) {
        Lineup lineup = lineupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lineup not found: " + id));

        lineup.setActive(false);
        lineupRepository.save(lineup);
    }
}