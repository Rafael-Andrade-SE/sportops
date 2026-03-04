package com.sportops.schedule.dto;

import com.sportops.schedule.domain.EventType;
import com.sportops.schedule.domain.Schedule;

import java.time.LocalDateTime;
import java.util.UUID;

public record ScheduleResponse(
        UUID id,
        String title,
        String description,
        EventType eventType,
        LocalDateTime eventDate,
        String location,
        Boolean active,
        LocalDateTime createdAt
) {
    public static ScheduleResponse from(Schedule schedule) {
        return new ScheduleResponse(
                schedule.getId(),
                schedule.getTitle(),
                schedule.getDescription(),
                schedule.getEventType(),
                schedule.getEventDate(),
                schedule.getLocation(),
                schedule.getActive(),
                schedule.getCreatedAt()
        );
    }
}