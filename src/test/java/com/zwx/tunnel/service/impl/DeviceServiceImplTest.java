package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.entity.Device;
import com.zwx.tunnel.repository.DeviceRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DeviceServiceImplTest {

    @Mock
    private DeviceRepository deviceRepository;
    @InjectMocks
    private DeviceServiceImpl deviceService;

    @Test
    void getByIdShouldThrowWhenNotFound() {
        when(deviceRepository.findById(1L)).thenReturn(Optional.empty());
        RuntimeException ex = assertThrows(RuntimeException.class, () -> deviceService.getById(1L));
        assertEquals("Device not found: 1", ex.getMessage());
    }

    @Test
    void updateShouldCopyFieldsAndSave() {
        Device existing = new Device();
        existing.setId(1L);
        Device request = new Device();
        request.setDeviceName("D1");
        request.setLocation("L1");
        when(deviceRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(deviceRepository.save(any(Device.class))).thenAnswer(i -> i.getArgument(0));

        Device saved = deviceService.update(1L, request);
        assertEquals("D1", saved.getDeviceName());
        assertEquals("L1", saved.getLocation());
        verify(deviceRepository).save(existing);
    }
}
