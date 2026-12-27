package com.nsr.registry.organisation.club;

import java.time.Instant;

public record ClubResponseDto(
        Long clubId,
        String clubName,
        String acronym,
        String registrationNumber,
        String email,
        String phoneNumber,
        String address,
        String district,
        boolean active,
        Instant createdAt
) {
}