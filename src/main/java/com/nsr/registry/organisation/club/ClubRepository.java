package com.nsr.registry.organisation.club;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ClubRepository extends JpaRepository<Club, Long> {

    boolean existsByClubNameIgnoreCaseAndDistrictIgnoreCase(String clubName, String district);

    boolean existsByRegistrationNumberIgnoreCase(String registrationNumber);

    boolean existsByClubNameIgnoreCaseAndDistrictIgnoreCaseAndClubIdNot(String clubName, String district, Long clubId);

    boolean existsByRegistrationNumberIgnoreCaseAndClubIdNot(String registrationNumber, Long clubId);

    List<Club> findAllByOrderByClubNameAsc();
}