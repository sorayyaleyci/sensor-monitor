package com.industrial.sensormonitor.repository;

import com.industrial.sensormonitor.model.SensorReading;
import com.industrial.sensormonitor.model.SensorType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SensorReadingRepository extends JpaRepository<SensorReading,Long> {

    // Find latest readings for a specific sensor
    List<SensorReading> findTop10BySensorIdOrderByTimestampDesc(String sensorId);

    // Find all readings by sensor type
    List<SensorReading> findBySensorTypeOrderByTimestampDesc(SensorType sensorType);

    // Find readings within a time range
    List<SensorReading> findByTimestampBetweenOrderByTimestampDesc(
            LocalDateTime start,
            LocalDateTime end
    );

    // Get latest reading for each sensor
    @Query("SELECT s FROM SensorReading s WHERE s.timestamp = " +
            "(SELECT MAX(s2.timestamp) FROM SensorReading s2 WHERE s2.sensorId = s.sensorId)")
    List<SensorReading> findLatestReadingPerSensor();
}
