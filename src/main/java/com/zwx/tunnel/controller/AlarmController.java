package com.zwx.tunnel.controller;

import com.zwx.tunnel.common.result.Result;
import com.zwx.tunnel.entity.Alarm;
import com.zwx.tunnel.service.DeviceService;
import com.zwx.tunnel.service.AlarmService;
import com.zwx.tunnel.vo.AlarmVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/alarm")
public class AlarmController {

    @Autowired
    private AlarmService alarmService;

    @Autowired
    private DeviceService deviceService;

    @GetMapping("/list")
    public Result<List<AlarmVO>> listAll() {
        List<AlarmVO> data = alarmService.listAll().stream()
                .map(this::toAlarmVO)
                .collect(Collectors.toList());
        return Result.success(data);
    }

    @GetMapping("/{id}")
    public Result<AlarmVO> getById(@PathVariable Long id) {
        return Result.success(toAlarmVO(alarmService.getById(id)));
    }

    @PostMapping
    public Result<AlarmVO> create(@RequestBody Alarm alarm) {
        return Result.success(toAlarmVO(alarmService.create(alarm)));
    }

    @PutMapping("/{id}")
    public Result<AlarmVO> update(@PathVariable Long id, @RequestBody Alarm alarm) {
        return Result.success(toAlarmVO(alarmService.update(id, alarm)));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        alarmService.delete(id);
        return Result.success();
    }

    private AlarmVO toAlarmVO(Alarm alarm) {
        AlarmVO vo = new AlarmVO();
        vo.setId(alarm.getId());
        vo.setAlarmType(alarm.getAlarmType());
        vo.setStatus(alarm.getStatus() == null ? null : String.valueOf(alarm.getStatus()));
        vo.setTime(alarm.getCreateTime() == null ? null : alarm.getCreateTime().toString());
        if (alarm.getDeviceId() != null) {
            try {
                vo.setDeviceName(deviceService.getById(alarm.getDeviceId()).getDeviceName());
            } catch (RuntimeException e) {
                vo.setDeviceName(null);
            }
        }
        return vo;
    }
}
