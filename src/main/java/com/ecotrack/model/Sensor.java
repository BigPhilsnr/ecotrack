package com.ecotrack.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "sensors")
public class Sensor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    private String location;

    @NotNull
    @Enumerated(EnumType.STRING)
    private SensorType type;

    public enum SensorType {
        TEMPERATURE, HUMIDITY, AIR_QUALITY, SOIL_MOISTURE, LIGHT_INTENSITY
    }

    @Column(name = "installed_date")
    private LocalDateTime installedDate;

    private boolean active = true;

    @OneToMany(mappedBy = "sensor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Reading> readings;

    // Constructors
    public Sensor() {}

    public Sensor(String name, String location, SensorType type, LocalDateTime installedDate) {
        this.name = name;
        this.location = location;
        this.type = type;
        this.installedDate = installedDate;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public SensorType getType() { return type; }
    public void setType(SensorType type) { this.type = type; }

    public LocalDateTime getInstalledDate() { return installedDate; }
    public void setInstalledDate(LocalDateTime installedDate) { this.installedDate = installedDate; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public List<Reading> getReadings() { return readings; }
    public void setReadings(List<Reading> readings) { this.readings = readings; }
}