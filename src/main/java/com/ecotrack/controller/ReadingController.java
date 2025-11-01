package com.ecotrack.controller;

import com.ecotrack.model.Reading;
import com.ecotrack.service.ReadingService;
import com.ecotrack.service.SensorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/readings")
public class ReadingController {

    @Autowired
    private ReadingService readingService;

    @Autowired
    private SensorService sensorService;

    @GetMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public List<Reading> getAllReadings() {
        return readingService.getAllReadings();
    }

    @GetMapping("/sensor/{sensorId}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public List<Reading> getReadingsBySensor(@PathVariable Long sensorId) {
        return sensorService.getSensorById(sensorId)
                .map(sensor -> readingService.getReadingsBySensor(sensor))
                .orElse(List.of());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Reading createReading(@RequestBody Reading reading) {
        return readingService.createReading(reading);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<Reading> getReadingById(@PathVariable Long id) {
        return readingService.getReadingById(id)
                .map(reading -> ResponseEntity.ok().body(reading))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteReading(@PathVariable Long id) {
        return readingService.getReadingById(id)
                .map(reading -> {
                    readingService.deleteReading(id);
                    return ResponseEntity.ok().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}