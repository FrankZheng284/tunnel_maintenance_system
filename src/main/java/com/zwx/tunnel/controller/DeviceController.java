package com.zwx.tunnel.controller;

import com.zwx.tunnel.common.result.Result;
import com.zwx.tunnel.dto.DeviceCreateDTO;
import com.zwx.tunnel.entity.Device;
import com.zwx.tunnel.service.DeviceTypeService;
import com.zwx.tunnel.service.DeviceService;
import com.zwx.tunnel.vo.DeviceVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/device")
public class DeviceController {

    @Autowired
    private DeviceService deviceService;

    @Autowired
    private DeviceTypeService deviceTypeService;

    @GetMapping("/list")
    public Result<List<DeviceVO>> listAll() {
        List<DeviceVO> data = deviceService.listAll().stream()
                .map(this::toDeviceVO)
                .collect(Collectors.toList());
        return Result.success(data);
    }

    @GetMapping("/{id}")
    public Result<DeviceVO> getById(@PathVariable Long id) {
        return Result.success(toDeviceVO(deviceService.getById(id)));
    }

    @PostMapping
    public Result<DeviceVO> create(@RequestBody DeviceCreateDTO dto) {
        Device device = new Device();
        device.setDeviceName(dto.getName());
        device.setDeviceTypeId(dto.getTypeId());
        device.setLocation(dto.getLocation());
        return Result.success(toDeviceVO(deviceService.create(device)));
    }

    @PutMapping("/{id}")
    public Result<DeviceVO> update(@PathVariable Long id, @RequestBody DeviceCreateDTO dto) {
        Device existing = deviceService.getById(id);
        existing.setDeviceName(dto.getName());
        existing.setDeviceTypeId(dto.getTypeId());
        existing.setLocation(dto.getLocation());
        return Result.success(toDeviceVO(deviceService.update(id, existing)));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        deviceService.delete(id);
        return Result.success();
    }

    private DeviceVO toDeviceVO(Device device) {
        DeviceVO vo = new DeviceVO();
        vo.setId(device.getId());
        vo.setName(device.getDeviceName());
        vo.setLocation(device.getLocation());
        if (device.getDeviceTypeId() != null) {
            try {
                vo.setTypeName(deviceTypeService.getById(device.getDeviceTypeId()).getTypeName());
            } catch (RuntimeException e) {
                vo.setTypeName(null);
            }
        }
        return vo;
    }
}
