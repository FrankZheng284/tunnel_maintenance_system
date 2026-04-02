package com.zwx.tunnel.controller;

import com.zwx.tunnel.common.result.Result;
import com.zwx.tunnel.dto.SensorDataDTO;
import com.zwx.tunnel.entity.SensorData;
import com.zwx.tunnel.service.SensorDataService;
import com.zwx.tunnel.vo.SensorDataVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/sensor")
public class SensorDataController {

    @Autowired
    private SensorDataService sensorDataService;

    @GetMapping("/list")
    public Result<List<SensorDataVO>> listAll() {
        List<SensorDataVO> data = sensorDataService.listAll().stream()
                .map(this::toSensorDataVO)
                .collect(Collectors.toList());
        return Result.success(data);
    }

    @GetMapping("/{id}")
    public Result<SensorDataVO> getById(@PathVariable Long id) {
        return Result.success(toSensorDataVO(sensorDataService.getById(id)));
    }

    @PostMapping
    public Result<SensorDataVO> create(@RequestBody SensorDataDTO dto) {
        return Result.success(toSensorDataVO(sensorDataService.saveAndCheck(dto)));
    }

    @PutMapping("/{id}")
    public Result<SensorDataVO> update(@PathVariable Long id, @RequestBody SensorDataDTO dto) {
        SensorData existing = sensorDataService.getById(id);
        existing.setDeviceId(dto.getDeviceId());
        existing.setTemperature(dto.getTemperature());
        existing.setHumidity(dto.getHumidity());
        existing.setCoValue(dto.getCo());
        return Result.success(toSensorDataVO(sensorDataService.update(id, existing)));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        sensorDataService.delete(id);
        return Result.success();
    }

    private SensorDataVO toSensorDataVO(SensorData sensorData) {
        SensorDataVO vo = new SensorDataVO();
        vo.setId(sensorData.getId());
        vo.setDeviceId(sensorData.getDeviceId());
        vo.setTemperature(sensorData.getTemperature());
        vo.setHumidity(sensorData.getHumidity());
        vo.setCo(sensorData.getCoValue());
        if (sensorData.getDataTime() != null) {
            vo.setTimestamp(sensorData.getDataTime().toString());
        } else if (sensorData.getCreateTime() != null) {
            vo.setTimestamp(sensorData.getCreateTime().toString());
        }
        return vo;
    }
}
