package com.sportops.equipment.dto;

import com.sportops.equipment.domain.EquipmentCondition;
import jakarta.validation.constraints.*;
import lombok.Builder;

@Builder
public record EquipmentRequest(

        @NotBlank(message = "Name is required")
        @Size(max = 100, message = "Name must have at most 100 characters")
        String name,

        @NotBlank(message = "Category is required")
        @Size(max = 50, message = "Category must have at most 50 characters")
        String category,

        @NotNull(message = "Quantity is required")
        @Min(value = 0, message = "Quantity must be at least 0")
        Integer quantity,

        @Size(max = 20, message = "Size must have at most 20 characters")
        String size,

        EquipmentCondition condition
) {}