package com.ecotrack.controller;

import com.ecotrack.model.Alert;
import com.ecotrack.service.AlertService;
import com.ecotrack.service.SensorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {

    @Autowired
    private AlertService alertService;

    @Autowired
    private SensorService sensorService;

    @GetMapping
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public List<Alert> getAllAlerts() {
        return alertService.getAllAlerts();
    }

    @GetMapping("/sensor/{sensorId}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public List<Alert> getAlertsBySensor(@PathVariable Long sensorId) {
        return sensorService.getSensorById(sensorId)
                .map(sensor -> alertService.getAlertsBySensor(sensor))
                .orElse(List.of());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Alert createAlert(@RequestBody Alert alert) {
        return alertService.createAlert(alert);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<Alert> getAlertById(@PathVariable Long id) {
        return alertService.getAlertById(id)
                .map(alert -> ResponseEntity.ok().body(alert))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Alert> updateAlert(@PathVariable Long id, @RequestBody Alert alertDetails) {
        return alertService.getAlertById(id)
                .map(alert -> {
                    alert.setMessage(alertDetails.getMessage());
                    alert.setType(alertDetails.getType());
                    alert.setAcknowledged(alertDetails.isAcknowledged());
                    return ResponseEntity.ok(alertService.updateAlert(alert));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteAlert(@PathVariable Long id) {
        return alertService.getAlertById(id)
                .map(alert -> {
                    alertService.deleteAlert(id);
                    return ResponseEntity.ok().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}