package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.dto.SensorDataDTO;
import com.zwx.tunnel.entity.SensorData;
import com.zwx.tunnel.repository.SensorDataRepository;
import com.zwx.tunnel.service.AlarmService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SensorDataServiceImplTest {

    @Mock
    private SensorDataRepository sensorDataRepository;
    @Mock
    private AlarmService alarmService;
    @InjectMocks
    private SensorDataServiceImpl sensorDataService;

    @Test
    void saveAndCheckShouldCreateAlarmFromSensorData() {
        SensorDataDTO dto = new SensorDataDTO();
        dto.setDeviceId(1L);
        dto.setTemperature(51.0);
        dto.setHumidity(81.0);
        dto.setCo(1100.0);

        SensorData saved = new SensorData();
        saved.setId(10L);
        saved.setDeviceId(1L);
        saved.setTemperature(51.0);
        saved.setHumidity(81.0);
        saved.setCoValue(1100.0);
        when(sensorDataRepository.save(any(SensorData.class))).thenReturn(saved);

        SensorData result = sensorDataService.saveAndCheck(dto);

        assertEquals(10L, result.getId());
        verify(alarmService).createAlarmFromSensorData(saved);
        verify(alarmService, never()).createAlarm(any(), any(), any());
    }

    @Test
    void saveAndCheckShouldMapDtoToEntity() {
        SensorDataDTO dto = new SensorDataDTO();
        dto.setDeviceId(2L);
        dto.setTemperature(30.0);
        dto.setHumidity(40.0);
        dto.setCo(500.0);

        SensorData saved = new SensorData();
        saved.setId(1L);
        when(sensorDataRepository.save(any(SensorData.class))).thenReturn(saved);

        sensorDataService.saveAndCheck(dto);

        ArgumentCaptor<SensorData> captor = ArgumentCaptor.forClass(SensorData.class);
        verify(sensorDataRepository).save(captor.capture());
        SensorData input = captor.getValue();
        assertEquals(2L, input.getDeviceId());
        assertEquals(30.0, input.getTemperature());
        assertEquals(40.0, input.getHumidity());
        assertEquals(500.0, input.getCoValue());
        assertNotNull(input.getCreateTime());
        assertNotNull(input.getDataTime());
    }

    @Test
    void getByIdShouldThrowWhenNotFound() {
        when(sensorDataRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> sensorDataService.getById(99L));
        assertEquals("SensorData not found: 99", ex.getMessage());
    }

    @Test
    void deleteShouldLoadAndDeleteEntity() {
        SensorData data = new SensorData();
        data.setId(3L);
        when(sensorDataRepository.findById(3L)).thenReturn(Optional.of(data));

        sensorDataService.delete(3L);

        verify(sensorDataRepository, times(1)).delete(eq(data));
    }
}
