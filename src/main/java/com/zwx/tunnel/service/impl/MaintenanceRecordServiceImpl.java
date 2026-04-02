package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.entity.MaintenanceRecord;
import com.zwx.tunnel.repository.MaintenanceRecordRepository;
import com.zwx.tunnel.repository.MaintenanceTaskRepository;
import com.zwx.tunnel.service.MaintenanceRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaintenanceRecordServiceImpl implements MaintenanceRecordService {

    @Autowired
    private MaintenanceRecordRepository maintenanceRecordRepository;

    @Autowired
    private MaintenanceTaskRepository maintenanceTaskRepository;

    @Override
    public List<MaintenanceRecord> listAll() {
        return maintenanceRecordRepository.findAll();
    }

    @Override
    public MaintenanceRecord getById(Long id) {
        return maintenanceRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MaintenanceRecord not found: " + id));
    }

    @Override
    public MaintenanceRecord create(MaintenanceRecord maintenanceRecord) {
        if (maintenanceRecord.getTaskId() == null ||
                !maintenanceTaskRepository.existsById(maintenanceRecord.getTaskId())) {
            throw new RuntimeException("MaintenanceTask not found: " + maintenanceRecord.getTaskId());
        }
        return maintenanceRecordRepository.save(maintenanceRecord);
    }

    @Override
    public MaintenanceRecord update(Long id, MaintenanceRecord maintenanceRecord) {
        MaintenanceRecord existing = maintenanceRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MaintenanceRecord not found: " + id));

        if (maintenanceRecord.getTaskId() == null ||
                !maintenanceTaskRepository.existsById(maintenanceRecord.getTaskId())) {
            throw new RuntimeException("MaintenanceTask not found: " + maintenanceRecord.getTaskId());
        }

        existing.setTaskId(maintenanceRecord.getTaskId());
        existing.setOperatorId(maintenanceRecord.getOperatorId());
        existing.setOperationContent(maintenanceRecord.getOperationContent());
        existing.setOperationTime(maintenanceRecord.getOperationTime());

        return maintenanceRecordRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        MaintenanceRecord existing = maintenanceRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("MaintenanceRecord not found: " + id));
        maintenanceRecordRepository.delete(existing);
    }
}
