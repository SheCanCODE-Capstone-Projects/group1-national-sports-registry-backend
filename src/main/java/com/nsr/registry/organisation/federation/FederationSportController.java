package com.nsr.registry.organisation.federation;

import java.util.List;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/federations/{federationId}/sports")
@RequiredArgsConstructor
public class FederationSportController {

    private final FederationSportService federationSportService;

    @GetMapping
    public List<FederationSportResponseDto> findByFederation(@PathVariable Long federationId) {
        return federationSportService.findByFederation(federationId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FederationSportResponseDto addSport(@PathVariable Long federationId,
                                               @Valid @RequestBody FederationSportCreateDto dto) {
        return federationSportService.addSport(federationId, dto);
    }

    @DeleteMapping("/{sportId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeSport(@PathVariable Long federationId, @PathVariable Long sportId) {
        federationSportService.removeSport(federationId, sportId);
    }
}