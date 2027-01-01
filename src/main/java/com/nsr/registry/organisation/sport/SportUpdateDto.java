package com.nsr.registry.organisation.sport;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SportUpdateDto(
        @NotBlank(message = "Sport name is required")
        @Size(max = 100, message = "Sport name must have at most 100 characters")
        String sportName,

        String description,

        @NotNull(message = "Active must be true or false")
        Boolean active
) {
    public SportUpdateDto {
        sportName = sportName == null ? null : sportName.strip();
    }
}