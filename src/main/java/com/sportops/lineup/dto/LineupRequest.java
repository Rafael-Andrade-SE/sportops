package com.sportops.lineup.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Builder
public record LineupRequest(

        @NotBlank(message = "Title is required")
        @Size(max = 100, message = "Title must have at most 100 characters")
        String title,

        @NotNull(message = "Match date is required")
        @Future(message = "Match date must be in the future")
        LocalDateTime matchDate,

        @Size(max = 100, message = "Opponent must have at most 100 characters")
        String opponent,

        @Size(max = 150, message = "Location must have at most 150 characters")
        String location,

        Set<UUID> athleteIds
) {}