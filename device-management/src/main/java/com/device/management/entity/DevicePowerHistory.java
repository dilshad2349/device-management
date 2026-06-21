package com.device.management.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "device_power_history")
public class DevicePowerHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "history_id")
    private Long historyId;

    @ManyToOne
    @JoinColumn(name = "device_id")
    private Device device;

    @Column(name = "power_status")
    private String powerStatus;

    @Column(name = "changed_at")
    private java.sql.Timestamp changedAt;

    public Long getHistoryId() {
        return historyId;
    }

    public void setHistoryId(Long historyId) {
        this.historyId = historyId;
    }

    public Device getDevice() {
        return device;
    }

    public void setDevice(Device device) {
        this.device = device;
    }

    public String getPowerStatus() {
        return powerStatus;
    }

    public void setPowerStatus(String powerStatus) {
        this.powerStatus = powerStatus;
    }

    public java.sql.Timestamp getChangedAt() {
        return changedAt;
    }

    public void setChangedAt(java.sql.Timestamp changedAt) {
        this.changedAt = changedAt;
    }
}