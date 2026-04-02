package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.entity.Alarm;
import com.zwx.tunnel.entity.MaintenanceRecord;
import com.zwx.tunnel.entity.MaintenanceTask;
import com.zwx.tunnel.repository.MaintenanceRecordRepository;
import com.zwx.tunnel.repository.MaintenanceTaskRepository;
import com.zwx.tunnel.service.MaintenanceTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MaintenanceTaskServiceImpl implements MaintenanceTaskService {

    private static final int TASK_STATUS_DONE = 1;

    @Autowired
    private MaintenanceTaskRepository maintenanceTaskRepository;

    @Autowired
    private MaintenanceRecordRepository maintenanceRecordRepository;

    @Override
    public List<MaintenanceTask> listAll() {
        return maintenanceTaskRepository.findAll();
    }

    @Override
    public MaintenanceTask getById(Long id) {
        return maintenanceTaskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MaintenanceTask not found: " + id));
    }

    @Override
    public MaintenanceTask create(MaintenanceTask maintenanceTask) {
        return maintenanceTaskRepository.save(maintenanceTask);
    }

    @Override
    public MaintenanceTask update(Long id, MaintenanceTask maintenanceTask) {
        MaintenanceTask existing = maintenanceTaskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MaintenanceTask not found: " + id));

        existing.setAlarmId(maintenanceTask.getAlarmId());
        existing.setDeviceId(maintenanceTask.getDeviceId());
        existing.setTaskTitle(maintenanceTask.getTaskTitle());
        existing.setTaskDescription(maintenanceTask.getTaskDescription());
        existing.setAssignedUserId(maintenanceTask.getAssignedUserId());
        existing.setPriority(maintenanceTask.getPriority());
        existing.setStatus(maintenanceTask.getStatus());
        existing.setCreateTime(maintenanceTask.getCreateTime());
        existing.setStartTime(maintenanceTask.getStartTime());
        existing.setFinishTime(maintenanceTask.getFinishTime());

        return maintenanceTaskRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        MaintenanceTask existing = maintenanceTaskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MaintenanceTask not found: " + id));
        maintenanceTaskRepository.delete(existing);
    }

    @Override
    @Transactional
    public MaintenanceTask createTaskByAlarm(Alarm alarm) {
        if (alarm == null) {
            return null;
        }

        if (alarm.getId() == null) {
            throw new RuntimeException("Alarm id is null");
        }

        MaintenanceTask existing = maintenanceTaskRepository.findByAlarmId(alarm.getId()).orElse(null);
        if (existing != null) {
            return existing;
        }

        MaintenanceTask task = new MaintenanceTask();
        task.setAlarmId(alarm.getId());
        task.setDeviceId(alarm.getDeviceId());
        task.setTaskTitle("Handle Alarm: " + alarm.getAlarmType());
        task.setTaskDescription(alarm.getAlarmMessage());
        task.setAssignedUserId(null);
        task.setPriority(alarm.getAlarmLevel());
        task.setStatus(0);
        task.setCreateTime(LocalDateTime.now());
        task.setStartTime(null);
        task.setFinishTime(null);

        return maintenanceTaskRepository.save(task);
    }

    @Override
    @Transactional
    public MaintenanceTask completeTask(Long taskId) {
        MaintenanceTask task = maintenanceTaskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("MaintenanceTask not found: " + taskId));

        task.setStatus(TASK_STATUS_DONE);
        task.setFinishTime(LocalDateTime.now());
        MaintenanceTask savedTask = maintenanceTaskRepository.save(task);

        MaintenanceRecord record = new MaintenanceRecord();
        record.setTaskId(savedTask.getId());
        record.setOperatorId(savedTask.getAssignedUserId());
        record.setOperationContent("Task completed successfully");
        record.setOperationTime(LocalDateTime.now());
        maintenanceRecordRepository.save(record);

        return savedTask;
    }
}
