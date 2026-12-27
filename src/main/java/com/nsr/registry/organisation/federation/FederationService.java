package com.nsr.registry.organisation.federation;

import java.util.List;

import com.nsr.registry.common.ConflictException;
import com.nsr.registry.common.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FederationService {

    private final FederationRepository federationRepository;
    private final FederationMapper federationMapper;

    public List<FederationResponseDto> findAll() {
        return federationRepository.findAllByOrderByFederationNameAsc().stream()
                .map(federationMapper::toResponse)
                .toList();
    }

    public FederationResponseDto findById(Long federationId) {
        return federationMapper.toResponse(getFederation(federationId));
    }

    @Transactional
    public FederationResponseDto create(FederationCreateDto dto) {
        if (federationRepository.existsByFederationNameIgnoreCase(dto.federationName())) {
            throw new ConflictException("Federation already exists: " + dto.federationName());
        }
        if (dto.acronym() != null && federationRepository.existsByAcronymIgnoreCase(dto.acronym())) {
            throw new ConflictException("Acronym already used: " + dto.acronym());
        }
        if (dto.registrationNumber() != null
                && federationRepository.existsByRegistrationNumberIgnoreCase(dto.registrationNumber())) {
            throw new ConflictException("Registration number already used: " + dto.registrationNumber());
        }
        return federationMapper.toResponse(federationRepository.save(federationMapper.toEntity(dto)));
    }

    @Transactional
    public FederationResponseDto update(Long federationId, FederationUpdateDto dto) {
        Federation federation = getFederation(federationId);
        if (federationRepository.existsByFederationNameIgnoreCaseAndFederationIdNot(
                dto.federationName(), federationId)) {
            throw new ConflictException("Federation already exists: " + dto.federationName());
        }
        if (dto.acronym() != null
                && federationRepository.existsByAcronymIgnoreCaseAndFederationIdNot(dto.acronym(), federationId)) {
            throw new ConflictException("Acronym already used: " + dto.acronym());
        }
        if (dto.registrationNumber() != null
                && federationRepository.existsByRegistrationNumberIgnoreCaseAndFederationIdNot(
                dto.registrationNumber(), federationId)) {
            throw new ConflictException("Registration number already used: " + dto.registrationNumber());
        }
        federationMapper.updateEntity(dto, federation);
        return federationMapper.toResponse(federation);
    }

    private Federation getFederation(Long federationId) {
        return federationRepository.findById(federationId)
                .orElseThrow(() -> new ResourceNotFoundException("Federation", federationId));
    }
}