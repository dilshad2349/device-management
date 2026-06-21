package com.device.management.repository;

import com.device.management.entity.DevicePowerHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DevicePowerHistoryRepository extends JpaRepository<DevicePowerHistory, Long> {
}