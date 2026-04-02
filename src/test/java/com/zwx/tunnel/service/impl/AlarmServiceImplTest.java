package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.entity.Alarm;
import com.zwx.tunnel.entity.SensorData;
import com.zwx.tunnel.repository.AlarmRepository;
import com.zwx.tunnel.service.MaintenanceTaskService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AlarmServiceImplTest {

    @Mock
    private AlarmRepository alarmRepository;
    @Mock
    private MaintenanceTaskService maintenanceTaskService;
    @InjectMocks
    private AlarmServiceImpl alarmService;

    @Test
    void createAlarmShouldSaveAndCreateTask() {
        Alarm saved = new Alarm();
        saved.setId(1L);
        saved.setDeviceId(2L);
        saved.setAlarmType("CO");
        when(alarmRepository.save(any(Alarm.class))).thenReturn(saved);

        Alarm result = alarmService.createAlarm(2L, "CO", 55.0);

        assertEquals(1L, result.getId());
        verify(maintenanceTaskService).createTaskByAlarm(saved);
    }

    @Test
    void createAlarmFromSensorDataShouldReturnNullWhenNoThresholdExceeded() {
        SensorData data = new SensorData();
        data.setDeviceId(1L);
        data.setTemperature(20.0);
        data.setHumidity(50.0);
        data.setCoValue(10.0);

        Alarm result = alarmService.createAlarmFromSensorData(data);

        assertNull(result);
    }

    @Test
    void createAlarmFromSensorDataShouldUseHighestPriorityRule() {
        SensorData data = new SensorData();
        data.setId(11L);
        data.setDeviceId(1L);
        data.setTemperature(60.0);
        data.setHumidity(95.0);
        data.setCoValue(80.0);

        Alarm saved = new Alarm();
        saved.setId(99L);
        when(alarmRepository.save(any(Alarm.class))).thenReturn(saved);

        alarmService.createAlarmFromSensorData(data);

        ArgumentCaptor<Alarm> captor = ArgumentCaptor.forClass(Alarm.class);
        verify(alarmRepository).save(captor.capture());
        Alarm toSave = captor.getValue();
        assertEquals("CO", toSave.getAlarmType());
        assertEquals(3, toSave.getAlarmLevel());
        verify(maintenanceTaskService).createTaskByAlarm(saved);
    }

    @Test
    void getByIdShouldThrowWhenNotFound() {
        when(alarmRepository.findById(123L)).thenReturn(Optional.empty());
        RuntimeException ex = assertThrows(RuntimeException.class, () -> alarmService.getById(123L));
        assertEquals("Alarm not found: 123", ex.getMessage());
    }
}
