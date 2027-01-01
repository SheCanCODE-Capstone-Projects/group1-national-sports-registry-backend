package com.nsr.registry.organisation.sport;

public record SportResponseDto(Long sportId, String sportName, String description, boolean active) {
}