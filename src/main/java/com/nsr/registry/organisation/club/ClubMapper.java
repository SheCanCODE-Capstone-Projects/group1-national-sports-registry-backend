package com.nsr.registry.organisation.club;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ClubMapper {

    @Mapping(target = "clubId", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Club toEntity(ClubCreateDto dto);

    @Mapping(target = "clubId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntity(ClubUpdateDto dto, @MappingTarget Club club);

    ClubResponseDto toResponse(Club club);
}