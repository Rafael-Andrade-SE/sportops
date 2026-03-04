package com.sportops.lineup.controller;

import com.sportops.lineup.dto.LineupRequest;
import com.sportops.lineup.dto.LineupResponse;
import com.sportops.lineup.service.LineupService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/lineups")
@RequiredArgsConstructor
public class LineupController {

    private final LineupService lineupService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<LineupResponse> create(@RequestBody @Valid LineupRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(lineupService.create(request));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'VIEWER')")
    public ResponseEntity<Page<LineupResponse>> findAll(
            @PageableDefault(size = 10, sort = "matchDate") Pageable pageable) {
        return ResponseEntity.ok(lineupService.findAll(pageable));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'VIEWER')")
    public ResponseEntity<LineupResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(lineupService.findById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<LineupResponse> update(@PathVariable UUID id,
                                                 @RequestBody @Valid LineupRequest request) {
        return ResponseEntity.ok(lineupService.update(id, request));
    }

    @PatchMapping("/{id}/cancel")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> cancel(@PathVariable UUID id) {
        lineupService.cancel(id);
        return ResponseEntity.noContent().build();
    }
}