package com.nsr.registry.organisation.sport;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface SportMapper {

    @Mapping(target = "sportId", ignore = true)
    @Mapping(target = "active", ignore = true)
    Sport toEntity(SportCreateDto dto);

    @Mapping(target = "sportId", ignore = true)
    void updateEntity(SportUpdateDto dto, @MappingTarget Sport sport);

    SportResponseDto toResponse(Sport sport);
}