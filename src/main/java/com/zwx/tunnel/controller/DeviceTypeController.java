package com.zwx.tunnel.controller;

import com.zwx.tunnel.common.result.Result;
import com.zwx.tunnel.dto.DeviceTypeDTO;
import com.zwx.tunnel.entity.DeviceType;
import com.zwx.tunnel.service.DeviceTypeService;
import com.zwx.tunnel.vo.DeviceTypeVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/device-type")
public class DeviceTypeController {

    @Autowired
    private DeviceTypeService deviceTypeService;

    @GetMapping("/list")
    public Result<List<DeviceTypeVO>> listAll() {
        List<DeviceTypeVO> data = deviceTypeService.listAll().stream()
                .map(this::toDeviceTypeVO)
                .collect(Collectors.toList());
        return Result.success(data);
    }

    @GetMapping("/{id}")
    public Result<DeviceTypeVO> getById(@PathVariable Long id) {
        return Result.success(toDeviceTypeVO(deviceTypeService.getById(id)));
    }

    @PostMapping
    public Result<DeviceTypeVO> create(@RequestBody DeviceTypeDTO dto) {
        DeviceType deviceType = new DeviceType();
        deviceType.setTypeName(dto.getTypeName());
        return Result.success(toDeviceTypeVO(deviceTypeService.create(deviceType)));
    }

    @PutMapping("/{id}")
    public Result<DeviceTypeVO> update(@PathVariable Long id, @RequestBody DeviceTypeDTO dto) {
        DeviceType existing = deviceTypeService.getById(id);
        existing.setTypeName(dto.getTypeName());
        return Result.success(toDeviceTypeVO(deviceTypeService.update(id, existing)));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        deviceTypeService.delete(id);
        return Result.success();
    }

    private DeviceTypeVO toDeviceTypeVO(DeviceType deviceType) {
        DeviceTypeVO vo = new DeviceTypeVO();
        vo.setId(deviceType.getId());
        vo.setTypeName(deviceType.getTypeName());
        return vo;
    }
}
