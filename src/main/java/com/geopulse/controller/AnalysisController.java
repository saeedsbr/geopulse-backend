package com.geopulse.controller;

import com.geopulse.dto.AnalysisResourceDTO;
import com.geopulse.service.AnalysisResourceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analysis")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"})
public class AnalysisController {

    private final AnalysisResourceService analysisResourceService;

    @GetMapping
    public ResponseEntity<List<AnalysisResourceDTO>> getAnalysis(
            @RequestParam(required = false) String countryIso) {
        return ResponseEntity.ok(analysisResourceService.getLatestAnalysis(countryIso));
    }
}
