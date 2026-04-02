package com.zwx.tunnel.service;

import com.zwx.tunnel.entity.MaintenanceRecord;

import java.util.List;

public interface MaintenanceRecordService {

    List<MaintenanceRecord> listAll();

    MaintenanceRecord getById(Long id);

    MaintenanceRecord create(MaintenanceRecord maintenanceRecord);

    MaintenanceRecord update(Long id, MaintenanceRecord maintenanceRecord);

    void delete(Long id);
}
