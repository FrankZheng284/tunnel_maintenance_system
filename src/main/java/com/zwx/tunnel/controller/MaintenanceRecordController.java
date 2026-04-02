package com.zwx.tunnel.controller;

import com.zwx.tunnel.common.result.Result;
import com.zwx.tunnel.dto.MaintenanceRecordDTO;
import com.zwx.tunnel.entity.MaintenanceRecord;
import com.zwx.tunnel.service.MaintenanceRecordService;
import com.zwx.tunnel.vo.MaintenanceRecordVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/maintenanceRecord")
public class MaintenanceRecordController {

    @Autowired
    private MaintenanceRecordService maintenanceRecordService;

    @GetMapping("/list")
    public Result<List<MaintenanceRecordVO>> listAll() {
        List<MaintenanceRecordVO> data = maintenanceRecordService.listAll().stream()
                .map(this::toMaintenanceRecordVO)
                .collect(Collectors.toList());
        return Result.success(data);
    }

    @GetMapping("/{id}")
    public Result<MaintenanceRecordVO> getById(@PathVariable Long id) {
        return Result.success(toMaintenanceRecordVO(maintenanceRecordService.getById(id)));
    }

    @PostMapping
    public Result<MaintenanceRecordVO> create(@RequestBody MaintenanceRecordDTO dto) {
        MaintenanceRecord record = new MaintenanceRecord();
        record.setTaskId(dto.getTaskId());
        record.setOperationContent(dto.getResult());
        record.setOperationTime(LocalDateTime.now());
        return Result.success(toMaintenanceRecordVO(maintenanceRecordService.create(record)));
    }

    @PutMapping("/{id}")
    public Result<MaintenanceRecordVO> update(@PathVariable Long id, @RequestBody MaintenanceRecordDTO dto) {
        MaintenanceRecord existing = maintenanceRecordService.getById(id);
        existing.setTaskId(dto.getTaskId());
        existing.setOperationContent(dto.getResult());
        existing.setOperationTime(LocalDateTime.now());
        return Result.success(toMaintenanceRecordVO(maintenanceRecordService.update(id, existing)));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        maintenanceRecordService.delete(id);
        return Result.success();
    }

    private MaintenanceRecordVO toMaintenanceRecordVO(MaintenanceRecord record) {
        MaintenanceRecordVO vo = new MaintenanceRecordVO();
        vo.setId(record.getId());
        vo.setResult(record.getOperationContent());
        vo.setTime(record.getOperationTime() == null ? null : record.getOperationTime().toString());
        return vo;
    }
}
