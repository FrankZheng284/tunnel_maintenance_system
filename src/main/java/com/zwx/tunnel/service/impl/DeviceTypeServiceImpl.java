package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.entity.DeviceType;
import com.zwx.tunnel.repository.DeviceTypeRepository;
import com.zwx.tunnel.service.DeviceTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceTypeServiceImpl implements DeviceTypeService {

    @Autowired
    private DeviceTypeRepository deviceTypeRepository;

    @Override
    public List<DeviceType> listAll() {
        return deviceTypeRepository.findAll();
    }

    @Override
    public DeviceType getById(Long id) {
        return deviceTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("DeviceType not found: " + id));
    }

    @Override
    public DeviceType create(DeviceType deviceType) {
        return deviceTypeRepository.save(deviceType);
    }

    @Override
    public DeviceType update(Long id, DeviceType deviceType) {
        DeviceType existing = deviceTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("DeviceType not found: " + id));

        existing.setTypeName(deviceType.getTypeName());
        existing.setTypeCode(deviceType.getTypeCode());
        existing.setDescription(deviceType.getDescription());
        existing.setCreateTime(deviceType.getCreateTime());

        return deviceTypeRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        DeviceType existing = deviceTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("DeviceType not found: " + id));
        deviceTypeRepository.delete(existing);
    }
}
