package com.nsr.registry.organisation.sport;

import java.util.List;

import com.nsr.registry.common.ConflictException;
import com.nsr.registry.common.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SportService {

    private final SportRepository sportRepository;
    private final SportMapper sportMapper;

    public List<SportResponseDto> findAll() {
        return sportRepository.findAllByOrderBySportNameAsc().stream()
                .map(sportMapper::toResponse)
                .toList();
    }

    public SportResponseDto findById(Long sportId) {
        return sportMapper.toResponse(getSport(sportId));
    }

    @Transactional
    public SportResponseDto create(SportCreateDto dto) {
        if (sportRepository.existsBySportNameIgnoreCase(dto.sportName())) {
            throw new ConflictException("Sport already exists: " + dto.sportName());
        }
        return sportMapper.toResponse(sportRepository.save(sportMapper.toEntity(dto)));
    }

    @Transactional
    public SportResponseDto update(Long sportId, SportUpdateDto dto) {
        Sport sport = getSport(sportId);
        if (sportRepository.existsBySportNameIgnoreCaseAndSportIdNot(dto.sportName(), sportId)) {
            throw new ConflictException("Sport already exists: " + dto.sportName());
        }
        sportMapper.updateEntity(dto, sport);
        return sportMapper.toResponse(sport);
    }

    private Sport getSport(Long sportId) {
        return sportRepository.findById(sportId)
                .orElseThrow(() -> new ResourceNotFoundException("Sport", sportId));
    }
}