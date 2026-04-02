package com.zwx.tunnel.service;

import com.zwx.tunnel.entity.Alarm;
import com.zwx.tunnel.entity.SensorData;

import java.util.List;

public interface AlarmService {

    List<Alarm> listAll();

    Alarm getById(Long id);

    Alarm create(Alarm alarm);

    Alarm createAlarm(Long deviceId, String type, Double value);

    Alarm update(Long id, Alarm alarm);

    void delete(Long id);

    Alarm createAlarmFromSensorData(SensorData data);
}
