package com.nsr.registry.organisation.federation;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FederationRepository extends JpaRepository<Federation, Long> {

    boolean existsByFederationNameIgnoreCase(String federationName);

    boolean existsByAcronymIgnoreCase(String acronym);

    boolean existsByRegistrationNumberIgnoreCase(String registrationNumber);

    boolean existsByFederationNameIgnoreCaseAndFederationIdNot(String federationName, Long federationId);

    boolean existsByAcronymIgnoreCaseAndFederationIdNot(String acronym, Long federationId);

    boolean existsByRegistrationNumberIgnoreCaseAndFederationIdNot(String registrationNumber, Long federationId);

    List<Federation> findAllByOrderByFederationNameAsc();
}