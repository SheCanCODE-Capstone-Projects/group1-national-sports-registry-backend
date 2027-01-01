package com.nsr.registry.organisation.federation;

import java.time.Instant;

public record FederationResponseDto(
        Long federationId,
        String federationName,
        String acronym,
        String registrationNumber,
        String email,
        String phoneNumber,
        String address,
        boolean active,
        Instant createdAt
) {
}