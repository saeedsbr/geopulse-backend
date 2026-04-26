package com.geopulse.controller;

import com.geopulse.dto.CountryDTO;
import com.geopulse.dto.CountryDashboardDTO;
import com.geopulse.service.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"})
public class CountryController {

    private final CountryService countryService;

    @GetMapping
    public ResponseEntity<List<CountryDTO>> getAllCountries() {
        return ResponseEntity.ok(countryService.getAllCountries());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CountryDTO> getCountryById(@PathVariable Long id) {
        return ResponseEntity.ok(countryService.getCountryById(id));
    }

    @GetMapping("/iso/{isoCode}")
    public ResponseEntity<CountryDTO> getCountryByIsoCode(@PathVariable String isoCode) {
        return ResponseEntity.ok(countryService.getCountryByIsoCode(isoCode));
    }

    @GetMapping("/iso/{isoCode}/dashboard")
    public ResponseEntity<CountryDashboardDTO> getCountryDashboard(@PathVariable String isoCode) {
        return ResponseEntity.ok(countryService.getCountryDashboard(isoCode));
    }

    @GetMapping("/analysis-watchlist")
    public ResponseEntity<List<CountryDTO>> getAnalysisWatchlistCountries() {
        return ResponseEntity.ok(countryService.getAnalysisWatchlistCountries());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CountryDTO> createCountry(@RequestBody CountryDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(countryService.createCountry(dto));
    }
}
