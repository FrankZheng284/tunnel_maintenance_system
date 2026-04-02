package com.zwx.tunnel.service;

import com.zwx.tunnel.dto.SensorDataDTO;
import com.zwx.tunnel.entity.SensorData;

import java.util.List;

public interface SensorDataService {

    List<SensorData> listAll();

    SensorData getById(Long id);

    SensorData create(SensorData sensorData);

    SensorData saveAndCheck(SensorDataDTO dto);

    SensorData update(Long id, SensorData sensorData);

    void delete(Long id);
}
