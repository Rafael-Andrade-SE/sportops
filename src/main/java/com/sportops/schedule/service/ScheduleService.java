package com.sportops.schedule.service;

import com.sportops.schedule.domain.EventType;
import com.sportops.schedule.domain.Schedule;
import com.sportops.schedule.dto.ScheduleRequest;
import com.sportops.schedule.dto.ScheduleResponse;
import com.sportops.schedule.repository.ScheduleRepository;
import com.sportops.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    @Transactional
    public ScheduleResponse create(ScheduleRequest request) {
        Schedule schedule = Schedule.builder()
                .title(request.title())
                .description(request.description())
                .eventType(request.eventType())
                .eventDate(request.eventDate())
                .location(request.location())
                .build();

        return ScheduleResponse.from(scheduleRepository.save(schedule));
    }

    @Transactional(readOnly = true)
    public Page<ScheduleResponse> findAll(Pageable pageable) {
        return scheduleRepository.findByActiveTrue(pageable)
                .map(ScheduleResponse::from);
    }

    @Transactional(readOnly = true)
    public ScheduleResponse findById(UUID id) {
        return scheduleRepository.findById(id)
                .map(ScheduleResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<ScheduleResponse> findByEventType(EventType eventType) {
        return scheduleRepository.findByEventType(eventType)
                .stream()
                .map(ScheduleResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ScheduleResponse> findByDateRange(LocalDateTime start, LocalDateTime end) {
        return scheduleRepository.findByEventDateBetween(start, end)
                .stream()
                .map(ScheduleResponse::from)
                .toList();
    }

    @Transactional
    public ScheduleResponse update(UUID id, ScheduleRequest request) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule not found: " + id));

        schedule.setTitle(request.title());
        schedule.setDescription(request.description());
        schedule.setEventType(request.eventType());
        schedule.setEventDate(request.eventDate());
        schedule.setLocation(request.location());

        return ScheduleResponse.from(scheduleRepository.save(schedule));
    }

    @Transactional
    public void cancel(UUID id) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule not found: " + id));

        schedule.setActive(false);
        scheduleRepository.save(schedule);
    }
}