package com.system.controller;

import com.system.entity.TelemetryRecord;
import com.system.repository.TelemetryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/telemetry")
@CrossOrigin(origins = "*") // Allows visual UI clients to query cleanly
public class TelemetryController {

    @Autowired
    private TelemetryRepository repository;
    private final RestTemplate restTemplate = new RestTemplate();
    private final String AI_ENGINE_URL = "http://localhost:8000/predict";

    @PostMapping("/submit")
    public ResponseEntity<TelemetryRecord> processTelemetry(@RequestBody TelemetryRecord record) {
        // 1. Build request context payload for AI engine evaluation
        Map<String, Object> aiPayload = Map.of(
            "temperature", record.getTemperature(),
            "vibration", record.getVibration(),
            "operationalHours", record.getOperationalHours()
        );

        // 2. Outbound call to execute ML Model classification metrics
        try {
            Map<String, Object> aiResponse = restTemplate.postForObject(AI_ENGINE_URL, aiPayload, Map.class);
            if (aiResponse != null) {
                record.setFailureRisk((boolean) aiResponse.get("failure_risk_detected"));
                record.setFailureProbability((double) aiResponse.get("failure_probability"));
            }
        } catch (Exception e) {
            record.setFailureRisk(false); // Safeguard runtime error boundary mapping defaults
        }

        // 3. Commit metrics log records safely inside storage engines
        TelemetryRecord saved = repository.save(record);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/history")
    public ResponseEntity<List<TelemetryRecord>> fetchAllHistory() {
        return ResponseEntity.ok(repository.findAll());
    }
}