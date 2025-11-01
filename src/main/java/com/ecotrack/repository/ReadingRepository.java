package com.ecotrack.repository;

import com.ecotrack.model.Reading;
import com.ecotrack.model.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReadingRepository extends JpaRepository<Reading, Long> {
    List<Reading> findBySensor(Sensor sensor);
    List<Reading> findBySensorAndTimestampBetween(Sensor sensor, LocalDateTime start, LocalDateTime end);

    @Query("SELECT r FROM Reading r WHERE r.sensor = :sensor ORDER BY r.timestamp DESC LIMIT 1")
    Reading findLatestBySensor(@Param("sensor") Sensor sensor);

    @Query("SELECT AVG(r.value) FROM Reading r WHERE r.sensor = :sensor AND r.timestamp BETWEEN :start AND :end")
    Double findAverageValueBySensorAndDateRange(@Param("sensor") Sensor sensor, @Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
}