package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.entity.MaintenanceRecord;
import com.zwx.tunnel.repository.MaintenanceRecordRepository;
import com.zwx.tunnel.repository.MaintenanceTaskRepository;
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
class MaintenanceRecordServiceImplTest {

    @Mock
    private MaintenanceRecordRepository maintenanceRecordRepository;
    @Mock
    private MaintenanceTaskRepository maintenanceTaskRepository;
    @InjectMocks
    private MaintenanceRecordServiceImpl maintenanceRecordService;

    @Test
    void createShouldThrowWhenTaskNotExists() {
        MaintenanceRecord input = new MaintenanceRecord();
        input.setTaskId(100L);
        when(maintenanceTaskRepository.existsById(100L)).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> maintenanceRecordService.create(input));
        assertEquals("MaintenanceTask not found: 100", ex.getMessage());
    }

    @Test
    void createShouldSaveWhenTaskExists() {
        MaintenanceRecord input = new MaintenanceRecord();
        input.setTaskId(1L);
        when(maintenanceTaskRepository.existsById(1L)).thenReturn(true);
        when(maintenanceRecordRepository.save(any(MaintenanceRecord.class))).thenReturn(input);

        MaintenanceRecord result = maintenanceRecordService.create(input);
        assertEquals(1L, result.getTaskId());
        verify(maintenanceRecordRepository).save(input);
    }

    @Test
    void updateShouldThrowWhenRecordNotFound() {
        when(maintenanceRecordRepository.findById(1L)).thenReturn(Optional.empty());
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> maintenanceRecordService.update(1L, new MaintenanceRecord()));
        assertEquals("MaintenanceRecord not found: 1", ex.getMessage());
    }
}
