package com.industrial.sensormonitor.controller;

import com.industrial.sensormonitor.model.SensorReading;
import com.industrial.sensormonitor.model.SensorType;
import com.industrial.sensormonitor.service.SensorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sensors")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // For now, allow all origins
public class SensorController {

    private final SensorService sensorService;

    // POST - Submit sensor reading manually
    @PostMapping("/readings")
    public ResponseEntity<SensorReading> submitReading(@RequestBody SensorReading reading) {
        SensorReading saved = sensorService.saveSensorReading(reading);
        return ResponseEntity.ok(saved);
    }

    // GET - Get all readings
    @GetMapping("/readings")
    public ResponseEntity<List<SensorReading>> getAllReadings() {
        return ResponseEntity.ok(sensorService.getAllReadings());
    }

    // GET - Get latest reading per sensor (for dashboard)
    @GetMapping("/readings/latest")
    public ResponseEntity<List<SensorReading>> getLatestReadings() {
        return ResponseEntity.ok(sensorService.getLatestPerSensor());
    }

    // GET - Get readings by sensor ID
    @GetMapping("/readings/{sensorId}")
    public ResponseEntity<List<SensorReading>> getReadingsBySensor(@PathVariable String sensorId) {
        return ResponseEntity.ok(sensorService.getLatestBySensorId(sensorId));
    }

    // GET - Get readings by sensor type
    @GetMapping("/readings/type/{type}")
    public ResponseEntity<List<SensorReading>> getReadingsByType(@PathVariable SensorType type) {
        return ResponseEntity.ok(sensorService.getReadingsByType(type));
    }

    // POST - Simulate a sensor reading (for testing)
    @PostMapping("/simulate")
    public ResponseEntity<SensorReading> simulateReading(
            @RequestParam String sensorId,
            @RequestParam SensorType type,
            @RequestParam String location) {
        SensorReading simulated = sensorService.generateSimulatedReading(sensorId, type, location);
        return ResponseEntity.ok(simulated);
    }
}

