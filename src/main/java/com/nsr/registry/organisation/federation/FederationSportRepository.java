package com.nsr.registry.organisation.federation;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FederationSportRepository extends JpaRepository<FederationSport, Long> {

    @EntityGraph(attributePaths = "sport")
    List<FederationSport> findByFederationFederationIdOrderBySportSportNameAsc(Long federationId);

    boolean existsByFederationFederationIdAndSportSportId(Long federationId, Long sportId);

    Optional<FederationSport> findByFederationFederationIdAndSportSportId(Long federationId, Long sportId);
}