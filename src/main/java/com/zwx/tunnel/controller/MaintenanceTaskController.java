package com.zwx.tunnel.controller;

import com.zwx.tunnel.common.result.Result;
import com.zwx.tunnel.dto.MaintenanceTaskDTO;
import com.zwx.tunnel.entity.MaintenanceTask;
import com.zwx.tunnel.service.MaintenanceTaskService;
import com.zwx.tunnel.vo.MaintenanceTaskVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/maintenanceTask")
public class MaintenanceTaskController {

    @Autowired
    private MaintenanceTaskService maintenanceTaskService;

    @GetMapping("/list")
    public Result<List<MaintenanceTaskVO>> listAll() {
        List<MaintenanceTaskVO> data = maintenanceTaskService.listAll().stream()
                .map(this::toMaintenanceTaskVO)
                .collect(Collectors.toList());
        return Result.success(data);
    }

    @GetMapping("/{id}")
    public Result<MaintenanceTaskVO> getById(@PathVariable Long id) {
        return Result.success(toMaintenanceTaskVO(maintenanceTaskService.getById(id)));
    }

    @PostMapping
    public Result<MaintenanceTaskVO> create(@RequestBody MaintenanceTaskDTO dto) {
        MaintenanceTask task = new MaintenanceTask();
        task.setAlarmId(dto.getAlarmId());
        task.setTaskDescription(dto.getDescription());
        task.setTaskTitle(dto.getDescription());
        return Result.success(toMaintenanceTaskVO(maintenanceTaskService.create(task)));
    }

    @PutMapping("/{id}")
    public Result<MaintenanceTaskVO> update(@PathVariable Long id, @RequestBody MaintenanceTaskDTO dto) {
        MaintenanceTask existing = maintenanceTaskService.getById(id);
        existing.setAlarmId(dto.getAlarmId());
        existing.setTaskDescription(dto.getDescription());
        existing.setTaskTitle(dto.getDescription());
        return Result.success(toMaintenanceTaskVO(maintenanceTaskService.update(id, existing)));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        maintenanceTaskService.delete(id);
        return Result.success();
    }

    private MaintenanceTaskVO toMaintenanceTaskVO(MaintenanceTask task) {
        MaintenanceTaskVO vo = new MaintenanceTaskVO();
        vo.setId(task.getId());
        vo.setDescription(task.getTaskDescription());
        vo.setStatus(task.getStatus() == null ? null : String.valueOf(task.getStatus()));
        return vo;
    }
}
