package com.system.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "equipment_telemetry")
public class TelemetryRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String equipmentId;
    private double temperature;
    private double vibration;
    private int operationalHours;
    private boolean failureRisk;
    private double failureProbability;
    private LocalDateTime timestamp;

    // Constructors
    public TelemetryRecord() {}
    public TelemetryRecord(String equipmentId, double temperature, double vibration, int operationalHours) {
        this.equipmentId = equipmentId;
        this.temperature = temperature;
        this.vibration = vibration;
        this.operationalHours = operationalHours;
        this.timestamp = LocalDateTime.now();
    }

    // Getters/Setters standard configurations
    public Long getId() { return id; }
    public String getEquipmentId() { return equipmentId; }
    public double getTemperature() { return temperature; }
    public double getVibration() { return vibration; }
    public int getOperationalHours() { return operationalHours; }
    public boolean isFailureRisk() { return failureRisk; }
    public void setFailureRisk(boolean failureRisk) { this.failureRisk = failureRisk; }
    public double getFailureProbability() { return failureProbability; }
    public void setFailureProbability(double prob) { this.failureProbability = prob; }
    public LocalDateTime getTimestamp() { return timestamp; }
}