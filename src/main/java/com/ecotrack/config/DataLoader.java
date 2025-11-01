package com.ecotrack.config;

import com.ecotrack.model.Sensor;
import com.ecotrack.model.User;
import com.ecotrack.repository.SensorRepository;
import com.ecotrack.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SensorRepository sensorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create admin user
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@ecotrack.com");
            admin.setRole(User.Role.ADMIN);
            userRepository.save(admin);
        }

        // Create regular user
        if (userRepository.findByUsername("user").isEmpty()) {
            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setEmail("user@ecotrack.com");
            user.setRole(User.Role.USER);
            userRepository.save(user);
        }

        // Create sample sensors
        if (sensorRepository.count() == 0) {
            Sensor tempSensor = new Sensor();
            tempSensor.setName("Temperature Sensor 1");
            tempSensor.setLocation("Room A");
            tempSensor.setType(Sensor.SensorType.TEMPERATURE);
            tempSensor.setActive(true);
            sensorRepository.save(tempSensor);

            Sensor humiditySensor = new Sensor();
            humiditySensor.setName("Humidity Sensor 1");
            humiditySensor.setLocation("Room A");
            humiditySensor.setType(Sensor.SensorType.HUMIDITY);
            humiditySensor.setActive(true);
            sensorRepository.save(humiditySensor);

            Sensor airQualitySensor = new Sensor();
            airQualitySensor.setName("Air Quality Sensor 1");
            airQualitySensor.setLocation("Room B");
            airQualitySensor.setType(Sensor.SensorType.AIR_QUALITY);
            airQualitySensor.setActive(true);
            sensorRepository.save(airQualitySensor);
        }
    }
}