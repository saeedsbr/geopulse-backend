package com.geopulse.controller;

import com.geopulse.dto.TimelineEventDTO;
import com.geopulse.service.TimelineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/countries/{id}/timeline")
@RequiredArgsConstructor
public class TimelineController {

    private final TimelineService timelineService;

    @GetMapping
    public ResponseEntity<List<TimelineEventDTO>> getTimeline(@PathVariable Long id) {
        return ResponseEntity.ok(timelineService.getCountryTimeline(id));
    }
}
