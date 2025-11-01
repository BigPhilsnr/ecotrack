package com.ecotrack.repository;

import com.ecotrack.model.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SensorRepository extends JpaRepository<Sensor, Long> {
    List<Sensor> findByActive(boolean active);
    List<Sensor> findByType(Sensor.SensorType type);
    List<Sensor> findByLocation(String location);
}