package com.nsr.registry.organisation.federation;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface FederationSportMapper {

    @Mapping(target = "federationId", source = "federation.federationId")
    @Mapping(target = "sportId", source = "sport.sportId")
    @Mapping(target = "sportName", source = "sport.sportName")
    FederationSportResponseDto toResponse(FederationSport federationSport);
}