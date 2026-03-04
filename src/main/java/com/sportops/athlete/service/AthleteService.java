package com.sportops.athlete.service;

import com.sportops.athlete.domain.Athlete;
import com.sportops.athlete.dto.AthleteRequest;
import com.sportops.athlete.dto.AthleteResponse;
import com.sportops.athlete.repository.AthleteRepository;
import com.sportops.shared.exception.BusinessException;
import com.sportops.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AthleteService {

    private final AthleteRepository athleteRepository;

    @Transactional
    public AthleteResponse create(AthleteRequest request) {
        if (athleteRepository.existsByEmail(request.email())) {
            throw new BusinessException("Email already in use: " + request.email());
        }

        if (request.shirtNumber() != null && athleteRepository.existsByShirtNumber(request.shirtNumber())) {
            throw new BusinessException("Shirt number already in use: " + request.shirtNumber());
        }

        Athlete athlete = Athlete.builder()
                .name(request.name())
                .email(request.email())
                .phone(request.phone())
                .birthDate(request.birthDate())
                .position(request.position())
                .shirtNumber(request.shirtNumber())
                .active(true)
                .build();

        return AthleteResponse.from(athleteRepository.save(athlete));
    }

    @Transactional(readOnly = true)
    public Page<AthleteResponse> findAll(Pageable pageable) {
        return athleteRepository.findByActiveTrue(pageable)
                .map(AthleteResponse::from);
    }

    @Transactional(readOnly = true)
    public AthleteResponse findById(UUID id) {
        return athleteRepository.findById(id)
                .map(AthleteResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Athlete not found: " + id));
    }

    @Transactional
    public AthleteResponse update(UUID id, AthleteRequest request) {
        Athlete athlete = athleteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Athlete not found: " + id));

        athlete.setName(request.name());
        athlete.setPhone(request.phone());
        athlete.setBirthDate(request.birthDate());
        athlete.setPosition(request.position());
        athlete.setShirtNumber(request.shirtNumber());

        return AthleteResponse.from(athleteRepository.save(athlete));
    }

    @Transactional
    public void deactivate(UUID id) {
        Athlete athlete = athleteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Athlete not found: " + id));

        athlete.setActive(false);
        athleteRepository.save(athlete);
    }
}