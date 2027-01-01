package com.nsr.registry.organisation.federation;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface FederationMapper {

    @Mapping(target = "federationId", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Federation toEntity(FederationCreateDto dto);

    @Mapping(target = "federationId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntity(FederationUpdateDto dto, @MappingTarget Federation federation);

    FederationResponseDto toResponse(Federation federation);
}