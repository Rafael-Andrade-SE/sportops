package com.sportops.athlete.repository;

import com.sportops.athlete.domain.Athlete;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AthleteRepository extends JpaRepository<Athlete, UUID> {

    Optional<Athlete> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByShirtNumber(Integer shirtNumber);

    Page<Athlete> findByActiveTrue(Pageable pageable);
}