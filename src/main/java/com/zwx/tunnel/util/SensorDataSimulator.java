package com.zwx.tunnel.util;

import com.zwx.tunnel.dto.SensorDataDTO;
import com.zwx.tunnel.entity.Device;
import com.zwx.tunnel.repository.DeviceRepository;
import com.zwx.tunnel.service.SensorDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Component
@RequiredArgsConstructor
public class SensorDataSimulator {

    private final SensorDataService sensorDataService;
    private final DeviceRepository deviceRepository;

    @Scheduled(fixedRate = 5000)
    public void generateAndSaveSensorData() {
        Long deviceId = resolveDeviceId();
        if (deviceId == null) {
            return;
        }

        SensorDataDTO dto = new SensorDataDTO();
        dto.setDeviceId(deviceId);
        dto.setTemperature(randomInRange(20.0, 80.0));
        dto.setHumidity(randomInRange(30.0, 90.0));
        dto.setCo(randomInRange(300.0, 1000.0));

        sensorDataService.saveAndCheck(dto);
    }

    private Long resolveDeviceId() {
        List<Device> devices = deviceRepository.findAll();
        if (devices.isEmpty()) {
            return null;
        }
        return devices.get(ThreadLocalRandom.current().nextInt(devices.size())).getId();
    }

    private double randomInRange(double min, double max) {
        return ThreadLocalRandom.current().nextDouble(min, max);
    }
}
