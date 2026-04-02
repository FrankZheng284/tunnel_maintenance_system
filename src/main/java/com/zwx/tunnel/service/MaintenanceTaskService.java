package com.zwx.tunnel.service;

import com.zwx.tunnel.entity.Alarm;
import com.zwx.tunnel.entity.MaintenanceTask;

import java.util.List;

public interface MaintenanceTaskService {

    List<MaintenanceTask> listAll();

    MaintenanceTask getById(Long id);

    MaintenanceTask create(MaintenanceTask maintenanceTask);

    MaintenanceTask update(Long id, MaintenanceTask maintenanceTask);

    void delete(Long id);

    MaintenanceTask createTaskByAlarm(Alarm alarm);

    MaintenanceTask completeTask(Long taskId);
}
