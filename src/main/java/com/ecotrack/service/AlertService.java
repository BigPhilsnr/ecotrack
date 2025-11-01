package com.ecotrack.service;

import com.ecotrack.model.Alert;
import com.ecotrack.model.Sensor;
import com.ecotrack.model.User;
import com.ecotrack.repository.AlertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AlertService {

    @Autowired
    private AlertRepository alertRepository;

    public List<Alert> getAllAlerts() {
        return alertRepository.findAll();
    }

    public List<Alert> getUnacknowledgedAlerts() {
        return alertRepository.findByAcknowledged(false);
    }

    public Optional<Alert> getAlertById(Long id) {
        return alertRepository.findById(id);
    }

    public List<Alert> getAlertsBySensor(Sensor sensor) {
        return alertRepository.findBySensor(sensor);
    }

    public List<Alert> getAlertsByUser(User user) {
        return alertRepository.findByUser(user);
    }

    public Alert createAlert(Alert alert) {
        return alertRepository.save(alert);
    }

    public Alert updateAlert(Alert alert) {
        return alertRepository.save(alert);
    }

    public void deleteAlert(Long id) {
        alertRepository.deleteById(id);
    }

    public List<Alert> getAlertsByType(Alert.AlertType type) {
        return alertRepository.findByType(type);
    }
}