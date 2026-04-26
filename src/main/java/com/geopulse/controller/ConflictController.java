package com.geopulse.controller;

import com.geopulse.dto.ConflictDTO;
import com.geopulse.dto.ConflictEventDTO;
import com.geopulse.dto.ConflictStatDTO;
import com.geopulse.service.ConflictService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conflicts")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class ConflictController {

    private final ConflictService conflictService;

    @GetMapping
    public ResponseEntity<List<ConflictDTO>> getAllConflicts() {
        return ResponseEntity.ok(conflictService.getAllConflicts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConflictDTO> getConflictById(@PathVariable Long id) {
        return ResponseEntity.ok(conflictService.getConflictById(id));
    }

    @GetMapping("/active")
    public ResponseEntity<List<ConflictDTO>> getActiveConflicts() {
        return ResponseEntity.ok(conflictService.getActiveConflicts());
    }

    @GetMapping("/region/{region}")
    public ResponseEntity<List<ConflictDTO>> getConflictsByRegion(@PathVariable String region) {
        return ResponseEntity.ok(conflictService.getConflictsByRegion(region));
    }

    @GetMapping("/country/{countryId}")
    public ResponseEntity<List<ConflictDTO>> getConflictsByCountry(@PathVariable Long countryId) {
        return ResponseEntity.ok(conflictService.getConflictsByCountry(countryId));
    }

    @GetMapping("/{id}/events")
    public ResponseEntity<List<ConflictEventDTO>> getConflictEvents(@PathVariable Long id) {
        return ResponseEntity.ok(conflictService.getConflictEvents(id));
    }

    @GetMapping("/{id}/stats")
    public ResponseEntity<List<ConflictStatDTO>> getConflictStats(@PathVariable Long id) {
        return ResponseEntity.ok(conflictService.getConflictStats(id));
    }

    @GetMapping("/events/recent")
    public ResponseEntity<List<ConflictEventDTO>> getRecentEvents(
            @RequestParam(defaultValue = "24") int hours) {
        return ResponseEntity.ok(conflictService.getRecentEvents(hours));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public ResponseEntity<ConflictDTO> createConflict(@RequestBody ConflictDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(conflictService.createConflict(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
    public ResponseEntity<ConflictDTO> updateConflict(@PathVariable Long id, @RequestBody ConflictDTO dto) {
        return ResponseEntity.ok(conflictService.updateConflict(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteConflict(@PathVariable Long id) {
        conflictService.deleteConflict(id);
        return ResponseEntity.noContent().build();
    }
}
