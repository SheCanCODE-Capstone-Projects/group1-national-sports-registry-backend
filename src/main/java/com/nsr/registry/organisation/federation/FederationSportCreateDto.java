package com.nsr.registry.organisation.federation;

import jakarta.validation.constraints.NotNull;

public record FederationSportCreateDto(
        @NotNull(message = "Sport is required")
        Long sportId
) {
}