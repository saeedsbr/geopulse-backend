package com.geopulse.controller;

import com.geopulse.dto.WarRoomDTO;
import com.geopulse.service.WarRoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/warroom")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class WarRoomController {

    private final WarRoomService warRoomService;

    @GetMapping
    public ResponseEntity<WarRoomDTO> getWarRoomData() {
        return ResponseEntity.ok(warRoomService.getWarRoomData());
    }
}
