package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.entity.Device;
import com.zwx.tunnel.repository.DeviceRepository;
import com.zwx.tunnel.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceServiceImpl implements DeviceService {

    @Autowired
    private DeviceRepository deviceRepository;

    @Override
    public List<Device> listAll() {
        return deviceRepository.findAll();
    }

    @Override
    public Device getById(Long id) {
        return deviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found: " + id));
    }

    @Override
    public Device create(Device device) {
        return deviceRepository.save(device);
    }

    @Override
    public Device update(Long id, Device device) {
        Device existing = deviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found: " + id));

        existing.setDeviceName(device.getDeviceName());
        existing.setDeviceCode(device.getDeviceCode());
        existing.setDeviceTypeId(device.getDeviceTypeId());
        existing.setLocation(device.getLocation());
        existing.setStatus(device.getStatus());
        existing.setInstallTime(device.getInstallTime());
        existing.setLastMaintenanceTime(device.getLastMaintenanceTime());
        existing.setCreateTime(device.getCreateTime());
        existing.setUpdateTime(device.getUpdateTime());

        return deviceRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        Device existing = deviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found: " + id));
        deviceRepository.delete(existing);
    }
}
