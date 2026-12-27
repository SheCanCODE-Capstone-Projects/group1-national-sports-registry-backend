package com.nsr.registry.organisation.club;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/clubs")
@RequiredArgsConstructor
public class ClubController {

    private final ClubService clubService;

    @GetMapping
    public List<ClubResponseDto> findAll() {
        return clubService.findAll();
    }

    @GetMapping("/{clubId}")
    public ClubResponseDto findById(@PathVariable Long clubId) {
        return clubService.findById(clubId);
    }

    @PostMapping
    public ResponseEntity<ClubResponseDto> create(@Valid @RequestBody ClubCreateDto dto) {
        ClubResponseDto created = clubService.create(dto);
        return ResponseEntity.created(URI.create("/api/v1/clubs/" + created.clubId())).body(created);
    }

    @PutMapping("/{clubId}")
    public ClubResponseDto update(@PathVariable Long clubId, @Valid @RequestBody ClubUpdateDto dto) {
        return clubService.update(clubId, dto);
    }
}