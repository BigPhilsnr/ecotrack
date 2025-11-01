package com.ecotrack.service;

import com.ecotrack.model.Reading;
import com.ecotrack.model.Sensor;
import com.ecotrack.repository.ReadingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ReadingService {

    @Autowired
    private ReadingRepository readingRepository;

    public List<Reading> getAllReadings() {
        return readingRepository.findAll();
    }

    public Optional<Reading> getReadingById(Long id) {
        return readingRepository.findById(id);
    }

    public List<Reading> getReadingsBySensor(Sensor sensor) {
        return readingRepository.findBySensor(sensor);
    }

    public List<Reading> getReadingsBySensorAndDateRange(Sensor sensor, LocalDateTime start, LocalDateTime end) {
        return readingRepository.findBySensorAndTimestampBetween(sensor, start, end);
    }

    public Reading createReading(Reading reading) {
        return readingRepository.save(reading);
    }

    public Reading updateReading(Reading reading) {
        return readingRepository.save(reading);
    }

    public void deleteReading(Long id) {
        readingRepository.deleteById(id);
    }

    public Reading getLatestReadingBySensor(Sensor sensor) {
        return readingRepository.findLatestBySensor(sensor);
    }

    public Double getAverageValueBySensorAndDateRange(Sensor sensor, LocalDateTime start, LocalDateTime end) {
        return readingRepository.findAverageValueBySensorAndDateRange(sensor, start, end);
    }
}