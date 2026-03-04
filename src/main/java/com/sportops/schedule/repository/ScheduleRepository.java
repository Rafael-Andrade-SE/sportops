package com.sportops.schedule.repository;

import com.sportops.schedule.domain.EventType;
import com.sportops.schedule.domain.Schedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, UUID> {

    Page<Schedule> findByActiveTrue(Pageable pageable);

    List<Schedule> findByEventType(EventType eventType);

    List<Schedule> findByEventDateBetween(LocalDateTime start, LocalDateTime end);
}