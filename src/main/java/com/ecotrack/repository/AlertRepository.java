package com.ecotrack.repository;

import com.ecotrack.model.Alert;
import com.ecotrack.model.Sensor;
import com.ecotrack.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AlertRepository extends JpaRepository<Alert, Long> {
    List<Alert> findByAcknowledged(boolean acknowledged);
    List<Alert> findBySensor(Sensor sensor);
    List<Alert> findByUser(User user);
    List<Alert> findByType(Alert.AlertType type);
}