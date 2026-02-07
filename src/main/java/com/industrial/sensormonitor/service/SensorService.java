package com.industrial.sensormonitor.service;

import com.industrial.sensormonitor.model.SensorReading;
import com.industrial.sensormonitor.model.SensorType;
import com.industrial.sensormonitor.repository.SensorReadingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Slf4j
public class SensorService {

    private final SensorReadingRepository repository;
    private final Random random = new Random();

    // Save a sensor reading
    public SensorReading saveSensorReading(SensorReading reading) {
        log.info("Saving sensor reading: {} - {} {}",
                reading.getSensorId(),
                reading.getValue(),
                reading.getUnit());
        return repository.save(reading);
    }

    // Get all readings
    public List<SensorReading> getAllReadings() {
        return repository.findAll();
    }

    // Get latest readings for a specific sensor
    public List<SensorReading> getLatestBySensorId(String sensorId) {
        return repository.findTop10BySensorIdOrderByTimestampDesc(sensorId);
    }

    // Get latest reading per sensor (for dashboard)
    public List<SensorReading> getLatestPerSensor() {
        return repository.findLatestReadingPerSensor();
    }

    // Get readings by type
    public List<SensorReading> getReadingsByType(SensorType type) {
        return repository.findBySensorTypeOrderByTimestampDesc(type);
    }

    // SENSOR SIMULATION METHOD
    public SensorReading generateSimulatedReading(String sensorId, SensorType type, String location) {
        SensorReading reading = new SensorReading();
        reading.setSensorId(sensorId);
        reading.setSensorType(type);
        reading.setLocation(location);
        reading.setTimestamp(LocalDateTime.now());

        // Generate realistic values based on sensor type
        switch (type) {
            case TEMPERATURE:
                reading.setValue(20.0 + random.nextDouble() * 80.0); // 20-100°C
                reading.setUnit("CELSIUS");
                break;
            case PRESSURE:
                reading.setValue(1.0 + random.nextDouble() * 9.0); // 1-10 bar
                reading.setUnit("BAR");
                break;
            case VIBRATION:
                reading.setValue(random.nextDouble() * 5.0); // 0-5 mm/s
                reading.setUnit("MM/S");
                break;
            case HUMIDITY:
                reading.setValue(30.0 + random.nextDouble() * 60.0); // 30-90%
                reading.setUnit("PERCENT");
                break;
            case FLOW_RATE:
                reading.setValue(10.0 + random.nextDouble() * 90.0); // 10-100 L/min
                reading.setUnit("L/MIN");
                break;
        }

        return saveSensorReading(reading);
    }
}
