package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.dto.SensorDataDTO;
import com.zwx.tunnel.entity.SensorData;
import com.zwx.tunnel.repository.SensorDataRepository;
import com.zwx.tunnel.service.AlarmService;
import com.zwx.tunnel.service.SensorDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SensorDataServiceImpl implements SensorDataService {

    @Autowired
    private SensorDataRepository sensorDataRepository;

    @Autowired
    private AlarmService alarmService;

    @Override
    public List<SensorData> listAll() {
        return sensorDataRepository.findAll();
    }

    @Override
    public SensorData getById(Long id) {
        return sensorDataRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SensorData not found: " + id));
    }

    @Override
    public SensorData create(SensorData sensorData) {
        return sensorDataRepository.save(sensorData);
    }

    @Override
    public SensorData saveAndCheck(SensorDataDTO dto) {
        SensorData sensorData = new SensorData();
        sensorData.setDeviceId(dto.getDeviceId());
        sensorData.setTemperature(dto.getTemperature());
        sensorData.setHumidity(dto.getHumidity());
        sensorData.setCoValue(dto.getCo());
        sensorData.setDataTime(LocalDateTime.now());
        sensorData.setCreateTime(LocalDateTime.now());

        SensorData saved = sensorDataRepository.save(sensorData);
        alarmService.createAlarmFromSensorData(saved);

        return saved;
    }

    @Override
    public SensorData update(Long id, SensorData sensorData) {
        SensorData existing = sensorDataRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SensorData not found: " + id));

        existing.setDeviceId(sensorData.getDeviceId());
        existing.setTemperature(sensorData.getTemperature());
        existing.setHumidity(sensorData.getHumidity());
        existing.setCoValue(sensorData.getCoValue());
        existing.setDataTime(sensorData.getDataTime());
        existing.setCreateTime(sensorData.getCreateTime());

        return sensorDataRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        SensorData existing = sensorDataRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SensorData not found: " + id));
        sensorDataRepository.delete(existing);
    }
}
