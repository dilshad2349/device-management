package com.device.management;

import com.device.management.entity.Device;
import com.device.management.repository.DeviceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class DataLoader implements CommandLineRunner {

    private final DeviceRepository deviceRepository;

    public DataLoader(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Override
    public void run(String... args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Device Name: ");
        String deviceName = scanner.nextLine();

        System.out.print("Enter Device Type: ");
        String deviceType = scanner.nextLine();

        System.out.print("Enter Location: ");
        String location = scanner.nextLine();

        Device device = new Device();

        device.setDeviceName(deviceName);
        device.setDeviceType(deviceType);
        device.setLocation(location);

        deviceRepository.save(device);

        System.out.println("Device Saved Successfully!");
    }
}