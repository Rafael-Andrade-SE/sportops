package com.sportops.lineup.dto;

import com.sportops.athlete.dto.AthleteResponse;
import com.sportops.lineup.domain.Lineup;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public record LineupResponse(
        UUID id,
        String title,
        LocalDateTime matchDate,
        String opponent,
        String location,
        Set<AthleteResponse> athletes,
        Boolean active,
        LocalDateTime createdAt
) {
    public static LineupResponse from(Lineup lineup) {
        return new LineupResponse(
                lineup.getId(),
                lineup.getTitle(),
                lineup.getMatchDate(),
                lineup.getOpponent(),
                lineup.getLocation(),
                lineup.getAthletes().stream()
                        .map(AthleteResponse::from)
                        .collect(Collectors.toSet()),
                lineup.getActive(),
                lineup.getCreatedAt()
        );
    }
}