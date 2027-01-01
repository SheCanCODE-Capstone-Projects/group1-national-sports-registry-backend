package com.nsr.registry.organisation.sport;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SportRepository extends JpaRepository<Sport, Long> {

    boolean existsBySportNameIgnoreCase(String sportName);

    boolean existsBySportNameIgnoreCaseAndSportIdNot(String sportName, Long sportId);

    List<Sport> findAllByOrderBySportNameAsc();
}