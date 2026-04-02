package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.entity.Alarm;
import com.zwx.tunnel.entity.MaintenanceRecord;
import com.zwx.tunnel.entity.MaintenanceTask;
import com.zwx.tunnel.repository.MaintenanceRecordRepository;
import com.zwx.tunnel.repository.MaintenanceTaskRepository;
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
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MaintenanceTaskServiceImplTest {

    @Mock
    private MaintenanceTaskRepository maintenanceTaskRepository;
    @Mock
    private MaintenanceRecordRepository maintenanceRecordRepository;
    @InjectMocks
    private MaintenanceTaskServiceImpl maintenanceTaskService;

    @Test
    void createTaskByAlarmShouldReturnNullWhenAlarmIsNull() {
        assertNull(maintenanceTaskService.createTaskByAlarm(null));
        verify(maintenanceTaskRepository, never()).save(any());
    }

    @Test
    void createTaskByAlarmShouldReturnExistingTask() {
        Alarm alarm = new Alarm();
        alarm.setId(10L);

        MaintenanceTask existing = new MaintenanceTask();
        existing.setId(20L);
        when(maintenanceTaskRepository.findByAlarmId(10L)).thenReturn(Optional.of(existing));

        MaintenanceTask result = maintenanceTaskService.createTaskByAlarm(alarm);
        assertEquals(20L, result.getId());
        verify(maintenanceTaskRepository, never()).save(any());
    }

    @Test
    void createTaskByAlarmShouldThrowWhenAlarmIdNull() {
        Alarm alarm = new Alarm();
        RuntimeException ex = assertThrows(RuntimeException.class, () -> maintenanceTaskService.createTaskByAlarm(alarm));
        assertEquals("Alarm id is null", ex.getMessage());
    }

    @Test
    void completeTaskShouldSetDoneAndCreateRecord() {
        MaintenanceTask task = new MaintenanceTask();
        task.setId(1L);
        task.setAssignedUserId(7L);
        when(maintenanceTaskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(maintenanceTaskRepository.save(any(MaintenanceTask.class))).thenAnswer(i -> i.getArgument(0));

        maintenanceTaskService.completeTask(1L);

        ArgumentCaptor<MaintenanceTask> taskCaptor = ArgumentCaptor.forClass(MaintenanceTask.class);
        verify(maintenanceTaskRepository).save(taskCaptor.capture());
        assertEquals(1, taskCaptor.getValue().getStatus());

        ArgumentCaptor<MaintenanceRecord> recordCaptor = ArgumentCaptor.forClass(MaintenanceRecord.class);
        verify(maintenanceRecordRepository).save(recordCaptor.capture());
        MaintenanceRecord record = recordCaptor.getValue();
        assertEquals(1L, record.getTaskId());
        assertEquals(7L, record.getOperatorId());
        assertEquals("Task completed successfully", record.getOperationContent());
    }
}
