package com.nsr.registry.organisation.federation;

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
@RequestMapping("/api/v1/federations")
@RequiredArgsConstructor
public class FederationController {

    private final FederationService federationService;

    @GetMapping
    public List<FederationResponseDto> findAll() {
        return federationService.findAll();
    }

    @GetMapping("/{federationId}")
    public FederationResponseDto findById(@PathVariable Long federationId) {
        return federationService.findById(federationId);
    }

    @PostMapping
    public ResponseEntity<FederationResponseDto> create(@Valid @RequestBody FederationCreateDto dto) {
        FederationResponseDto created = federationService.create(dto);
        return ResponseEntity.created(URI.create("/api/v1/federations/" + created.federationId())).body(created);
    }

    @PutMapping("/{federationId}")
    public FederationResponseDto update(@PathVariable Long federationId, @Valid @RequestBody FederationUpdateDto dto) {
        return federationService.update(federationId, dto);
    }
}