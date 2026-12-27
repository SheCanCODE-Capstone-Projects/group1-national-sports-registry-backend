package com.nsr.registry.organisation.club;

import java.util.List;

import com.nsr.registry.common.ConflictException;
import com.nsr.registry.common.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ClubService {

    private final ClubRepository clubRepository;
    private final ClubMapper clubMapper;

    public List<ClubResponseDto> findAll() {
        return clubRepository.findAllByOrderByClubNameAsc().stream()
                .map(clubMapper::toResponse)
                .toList();
    }

    public ClubResponseDto findById(Long clubId) {
        return clubMapper.toResponse(getClub(clubId));
    }

    @Transactional
    public ClubResponseDto create(ClubCreateDto dto) {
        if (clubRepository.existsByClubNameIgnoreCaseAndDistrictIgnoreCase(dto.clubName(), dto.district())) {
            throw new ConflictException("Club already exists in " + dto.district() + ": " + dto.clubName());
        }
        if (dto.registrationNumber() != null
                && clubRepository.existsByRegistrationNumberIgnoreCase(dto.registrationNumber())) {
            throw new ConflictException("Registration number already used: " + dto.registrationNumber());
        }
        return clubMapper.toResponse(clubRepository.save(clubMapper.toEntity(dto)));
    }

    @Transactional
    public ClubResponseDto update(Long clubId, ClubUpdateDto dto) {
        Club club = getClub(clubId);
        if (clubRepository.existsByClubNameIgnoreCaseAndDistrictIgnoreCaseAndClubIdNot(
                dto.clubName(), dto.district(), clubId)) {
            throw new ConflictException("Club already exists in " + dto.district() + ": " + dto.clubName());
        }
        if (dto.registrationNumber() != null
                && clubRepository.existsByRegistrationNumberIgnoreCaseAndClubIdNot(dto.registrationNumber(), clubId)) {
            throw new ConflictException("Registration number already used: " + dto.registrationNumber());
        }
        clubMapper.updateEntity(dto, club);
        return clubMapper.toResponse(club);
    }

    private Club getClub(Long clubId) {
        return clubRepository.findById(clubId)
                .orElseThrow(() -> new ResourceNotFoundException("Club", clubId));
    }
}