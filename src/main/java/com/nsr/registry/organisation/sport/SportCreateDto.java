package com.nsr.registry.organisation.sport;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SportCreateDto(
        @NotBlank(message = "Sport name is required")
        @Size(max = 100, message = "Sport name must have at most 100 characters")
        String sportName,

        String description
) {
    public SportCreateDto {
        sportName = sportName == null ? null : sportName.strip();
    }
}