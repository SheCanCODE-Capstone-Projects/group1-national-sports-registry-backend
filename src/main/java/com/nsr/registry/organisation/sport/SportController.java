package com.nsr.registry.organisation.sport;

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
@RequestMapping("/api/v1/sports")
@RequiredArgsConstructor
public class SportController {

    private final SportService sportService;

    @GetMapping
    public List<SportResponseDto> findAll() {
        return sportService.findAll();
    }

    @GetMapping("/{sportId}")
    public SportResponseDto findById(@PathVariable Long sportId) {
        return sportService.findById(sportId);
    }

    @PostMapping
    public ResponseEntity<SportResponseDto> create(@Valid @RequestBody SportCreateDto dto) {
        SportResponseDto created = sportService.create(dto);
        return ResponseEntity.created(URI.create("/api/v1/sports/" + created.sportId())).body(created);
    }

    @PutMapping("/{sportId}")
    public SportResponseDto update(@PathVariable Long sportId, @Valid @RequestBody SportUpdateDto dto) {
        return sportService.update(sportId, dto);
    }
}
