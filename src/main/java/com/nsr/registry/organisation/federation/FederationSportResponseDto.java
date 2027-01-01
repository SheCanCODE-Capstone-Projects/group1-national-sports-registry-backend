package com.nsr.registry.organisation.federation;

import java.time.Instant;

public record FederationSportResponseDto(
        Long federationSportId,
        Long federationId,
        Long sportId,
        String sportName,
        Instant assignedAt
) {
}