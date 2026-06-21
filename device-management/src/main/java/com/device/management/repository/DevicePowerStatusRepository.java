package com.device.management.repository;

import com.device.management.entity.DevicePowerStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DevicePowerStatusRepository extends JpaRepository<DevicePowerStatus, Long> {
}