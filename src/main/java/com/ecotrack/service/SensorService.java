package com.ecotrack.service;

import com.ecotrack.model.Sensor;
import com.ecotrack.repository.SensorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SensorService {

    @Autowired
    private SensorRepository sensorRepository;

    public List<Sensor> getAllSensors() {
        return sensorRepository.findAll();
    }

    public List<Sensor> getActiveSensors() {
        return sensorRepository.findByActive(true);
    }

    public Optional<Sensor> getSensorById(Long id) {
        return sensorRepository.findById(id);
    }

    public Sensor createSensor(Sensor sensor) {
        return sensorRepository.save(sensor);
    }

    public Sensor updateSensor(Sensor sensor) {
        return sensorRepository.save(sensor);
    }

    public void deleteSensor(Long id) {
        sensorRepository.deleteById(id);
    }

    public List<Sensor> getSensorsByType(Sensor.SensorType type) {
        return sensorRepository.findByType(type);
    }

    public List<Sensor> getSensorsByLocation(String location) {
        return sensorRepository.findByLocation(location);
    }
}