package com.sportops.equipment.service;

import com.sportops.equipment.domain.Equipment;
import com.sportops.equipment.domain.EquipmentCondition;
import com.sportops.equipment.dto.EquipmentRequest;
import com.sportops.equipment.dto.EquipmentResponse;
import com.sportops.equipment.repository.EquipmentRepository;
import com.sportops.shared.exception.BusinessException;
import com.sportops.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EquipmentService {

    private final EquipmentRepository equipmentRepository;

    @Transactional
    public EquipmentResponse create(EquipmentRequest request) {
        if (equipmentRepository.existsByNameAndCategory(request.name(), request.category())) {
            throw new BusinessException("Equipment already exists with name: " + request.name() + " and category: " + request.category());
        }

        Equipment equipment = Equipment.builder()
                .name(request.name())
                .category(request.category())
                .quantity(request.quantity())
                .size(request.size())
                .condition(request.condition() != null ? request.condition() : EquipmentCondition.NEW)
                .build();

        return EquipmentResponse.from(equipmentRepository.save(equipment));
    }

    @Transactional(readOnly = true)
    public Page<EquipmentResponse> findAll(Pageable pageable) {
        return equipmentRepository.findByActiveTrue(pageable)
                .map(EquipmentResponse::from);
    }

    @Transactional(readOnly = true)
    public EquipmentResponse findById(UUID id) {
        return equipmentRepository.findById(id)
                .map(EquipmentResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Equipment not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<EquipmentResponse> findByCategory(String category) {
        return equipmentRepository.findByCategory(category)
                .stream()
                .map(EquipmentResponse::from)
                .toList();
    }

    @Transactional
    public EquipmentResponse update(UUID id, EquipmentRequest request) {
        Equipment equipment = equipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipment not found: " + id));

        equipment.setName(request.name());
        equipment.setCategory(request.category());
        equipment.setQuantity(request.quantity());
        equipment.setSize(request.size());
        if (request.condition() != null) {
            equipment.setCondition(request.condition());
        }

        return EquipmentResponse.from(equipmentRepository.save(equipment));
    }

    @Transactional
    public void deactivate(UUID id) {
        Equipment equipment = equipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipment not found: " + id));

        equipment.setActive(false);
        equipmentRepository.save(equipment);
    }
}