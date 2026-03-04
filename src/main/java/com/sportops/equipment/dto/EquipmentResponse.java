package com.sportops.equipment.dto;

import com.sportops.equipment.domain.Equipment;
import com.sportops.equipment.domain.EquipmentCondition;

import java.time.LocalDateTime;
import java.util.UUID;

public record EquipmentResponse(
        UUID id,
        String name,
        String category,
        Integer quantity,
        String size,
        EquipmentCondition condition,
        Boolean active,
        LocalDateTime createdAt
) {
    public static EquipmentResponse from(Equipment equipment) {
        return new EquipmentResponse(
                equipment.getId(),
                equipment.getName(),
                equipment.getCategory(),
                equipment.getQuantity(),
                equipment.getSize(),
                equipment.getCondition(),
                equipment.getActive(),
                equipment.getCreatedAt()
        );
    }
}