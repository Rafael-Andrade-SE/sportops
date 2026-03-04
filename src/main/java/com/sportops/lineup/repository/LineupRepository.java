package com.sportops.lineup.repository;

import com.sportops.lineup.domain.Lineup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface LineupRepository extends JpaRepository<Lineup, UUID> {

    Page<Lineup> findByActiveTrue(Pageable pageable);
}