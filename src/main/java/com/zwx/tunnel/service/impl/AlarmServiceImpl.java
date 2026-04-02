package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.entity.Alarm;
import com.zwx.tunnel.entity.SensorData;
import com.zwx.tunnel.repository.AlarmRepository;
import com.zwx.tunnel.service.AlarmService;
import com.zwx.tunnel.service.MaintenanceTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AlarmServiceImpl implements AlarmService {

    private static final double TEMP_THRESHOLD = 40.0;
    private static final double HUMIDITY_THRESHOLD = 90.0;
    private static final double CO_THRESHOLD = 50.0;
    private static final int ALARM_STATUS_NEW = 0;

    @Autowired
    private AlarmRepository alarmRepository;

    @Autowired
    private MaintenanceTaskService maintenanceTaskService;

    @Override
    public List<Alarm> listAll() {
        return alarmRepository.findAll();
    }

    @Override
    public Alarm getById(Long id) {
        return alarmRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alarm not found: " + id));
    }

    @Override
    @Transactional
    public Alarm create(Alarm alarm) {
        Alarm saved = alarmRepository.save(alarm);
        maintenanceTaskService.createTaskByAlarm(saved);
        return saved;
    }

    @Override
    @Transactional
    public Alarm createAlarm(Long deviceId, String type, Double value) {
        Alarm alarm = new Alarm();
        alarm.setDeviceId(deviceId);
        alarm.setAlarmType(type);
        alarm.setAlarmLevel(1);
        alarm.setAlarmMessage(type + " exceeded threshold: " + value);
        alarm.setStatus(ALARM_STATUS_NEW);
        alarm.setCreateTime(LocalDateTime.now());

        Alarm saved = alarmRepository.save(alarm);
        maintenanceTaskService.createTaskByAlarm(saved);
        return saved;
    }

    @Override
    public Alarm update(Long id, Alarm alarm) {
        Alarm existing = alarmRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alarm not found: " + id));

        existing.setDeviceId(alarm.getDeviceId());
        existing.setSensorDataId(alarm.getSensorDataId());
        existing.setAlarmType(alarm.getAlarmType());
        existing.setAlarmLevel(alarm.getAlarmLevel());
        existing.setAlarmMessage(alarm.getAlarmMessage());
        existing.setStatus(alarm.getStatus());
        existing.setCreateTime(alarm.getCreateTime());
        existing.setResolveTime(alarm.getResolveTime());

        return alarmRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        Alarm existing = alarmRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alarm not found: " + id));
        alarmRepository.delete(existing);
    }

    @Override
    @Transactional
    public Alarm createAlarmFromSensorData(SensorData data) {
        if (data == null) {
            return null;
        }

        String alarmType = null;
        int alarmLevel = 0;
        String alarmMessage = null;

        if (data.getCoValue() != null && data.getCoValue() > CO_THRESHOLD) {
            alarmType = "CO";
            alarmLevel = 3;
            alarmMessage = "CO value exceeded threshold";
        } else if (data.getTemperature() != null && data.getTemperature() > TEMP_THRESHOLD) {
            alarmType = "TEMPERATURE";
            alarmLevel = 2;
            alarmMessage = "Temperature exceeded threshold";
        } else if (data.getHumidity() != null && data.getHumidity() > HUMIDITY_THRESHOLD) {
            alarmType = "HUMIDITY";
            alarmLevel = 1;
            alarmMessage = "Humidity exceeded threshold";
        }

        if (alarmType == null) {
            return null;
        }

        Alarm alarm = new Alarm();
        alarm.setDeviceId(data.getDeviceId());
        alarm.setSensorDataId(data.getId());
        alarm.setAlarmType(alarmType);
        alarm.setAlarmLevel(alarmLevel);
        alarm.setAlarmMessage(alarmMessage);
        alarm.setStatus(ALARM_STATUS_NEW);
        alarm.setCreateTime(LocalDateTime.now());

        Alarm saved = alarmRepository.save(alarm);
        maintenanceTaskService.createTaskByAlarm(saved);
        return saved;
    }
}
