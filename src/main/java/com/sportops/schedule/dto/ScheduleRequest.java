package com.sportops.schedule.dto;

import com.sportops.schedule.domain.EventType;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ScheduleRequest(

        @NotBlank(message = "Title is required")
        @Size(max = 100, message = "Title must have at most 100 characters")
        String title,

        String description,

        @NotNull(message = "Event type is required")
        EventType eventType,

        @NotNull(message = "Event date is required")
        @Future(message = "Event date must be in the future")
        LocalDateTime eventDate,

        @Size(max = 150, message = "Location must have at most 150 characters")
        String location
) {}