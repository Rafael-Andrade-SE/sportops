package com.sportops.schedule.controller;

import com.sportops.schedule.domain.EventType;
import com.sportops.schedule.dto.ScheduleRequest;
import com.sportops.schedule.dto.ScheduleResponse;
import com.sportops.schedule.service.ScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/schedules")
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService scheduleService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<ScheduleResponse> create(@RequestBody @Valid ScheduleRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(scheduleService.create(request));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'VIEWER')")
    public ResponseEntity<Page<ScheduleResponse>> findAll(
            @PageableDefault(size = 10, sort = "eventDate") Pageable pageable) {
        return ResponseEntity.ok(scheduleService.findAll(pageable));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'VIEWER')")
    public ResponseEntity<ScheduleResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(scheduleService.findById(id));
    }

    @GetMapping("/type/{eventType}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'VIEWER')")
    public ResponseEntity<List<ScheduleResponse>> findByEventType(@PathVariable EventType eventType) {
        return ResponseEntity.ok(scheduleService.findByEventType(eventType));
    }

    @GetMapping("/range")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'VIEWER')")
    public ResponseEntity<List<ScheduleResponse>> findByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(scheduleService.findByDateRange(start, end));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<ScheduleResponse> update(@PathVariable UUID id,
                                                   @RequestBody @Valid ScheduleRequest request) {
        return ResponseEntity.ok(scheduleService.update(id, request));
    }

    @PatchMapping("/{id}/cancel")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> cancel(@PathVariable UUID id) {
        scheduleService.cancel(id);
        return ResponseEntity.noContent().build();
    }
}