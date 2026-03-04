package com.sportops.athlete.dto;

import jakarta.validation.constraints.*;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record AthleteRequest(

        @NotBlank(message = "Name is required")
        @Size(max = 100, message = "Name must have at most 100 characters")
        String name,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        String email,

        @Size(max = 20, message = "Phone must have at most 20 characters")
        String phone,

        @NotNull(message = "Birth date is required")
        @Past(message = "Birth date must be in the past")
        LocalDate birthDate,

        @NotBlank(message = "Position is required")
        String position,

        @Min(value = 1, message = "Shirt number must be at least 1")
        @Max(value = 99, message = "Shirt number must be at most 99")
        Integer shirtNumber
) {}