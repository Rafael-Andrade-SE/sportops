package com.sportops.athlete.dto;

import com.sportops.athlete.domain.Athlete;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record AthleteResponse(
        UUID id,
        String name,
        String email,
        String phone,
        LocalDate birthDate,
        String position,
        Integer shirtNumber,
        Boolean active,
        LocalDateTime createdAt
) {
    public static AthleteResponse from(Athlete athlete) {
        return new AthleteResponse(
                athlete.getId(),
                athlete.getName(),
                athlete.getEmail(),
                athlete.getPhone(),
                athlete.getBirthDate(),
                athlete.getPosition(),
                athlete.getShirtNumber(),
                athlete.getActive(),
                athlete.getCreatedAt()
        );
    }
}