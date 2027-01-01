package com.nsr.registry.organisation.federation;

import java.util.List;

import com.nsr.registry.common.ConflictException;
import com.nsr.registry.common.ResourceNotFoundException;
import com.nsr.registry.organisation.sport.Sport;
import com.nsr.registry.organisation.sport.SportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FederationSportService {

    private final FederationSportRepository federationSportRepository;
    private final FederationRepository federationRepository;
    private final SportRepository sportRepository;
    private final FederationSportMapper federationSportMapper;

    public List<FederationSportResponseDto> findByFederation(Long federationId) {
        getFederation(federationId);
        return federationSportRepository.findByFederationFederationIdOrderBySportSportNameAsc(federationId).stream()
                .map(federationSportMapper::toResponse)
                .toList();
    }

    @Transactional
    public FederationSportResponseDto addSport(Long federationId, FederationSportCreateDto dto) {
        Federation federation = getFederation(federationId);
        Sport sport = sportRepository.findById(dto.sportId())
                .orElseThrow(() -> new ResourceNotFoundException("Sport", dto.sportId()));

        if (!federation.isActive()) {
            throw new ConflictException("Federation is not active: " + federation.getFederationName());
        }
        if (!sport.isActive()) {
            throw new ConflictException("Sport is not active: " + sport.getSportName());
        }
        if (federationSportRepository.existsByFederationFederationIdAndSportSportId(federationId, dto.sportId())) {
            throw new ConflictException("This federation already manages " + sport.getSportName());
        }

        FederationSport federationSport = new FederationSport();
        federationSport.setFederation(federation);
        federationSport.setSport(sport);
        return federationSportMapper.toResponse(federationSportRepository.save(federationSport));
    }

    @Transactional
    public void removeSport(Long federationId, Long sportId) {
        FederationSport federationSport = federationSportRepository
                .findByFederationFederationIdAndSportSportId(federationId, sportId)
                .orElseThrow(() -> new ResourceNotFoundException("Sport in this federation", sportId));
        federationSportRepository.delete(federationSport);
    }

    private Federation getFederation(Long federationId) {
        return federationRepository.findById(federationId)
                .orElseThrow(() -> new ResourceNotFoundException("Federation", federationId));
    }
}