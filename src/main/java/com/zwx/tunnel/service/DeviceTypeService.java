package com.zwx.tunnel.service;

import com.zwx.tunnel.entity.DeviceType;

import java.util.List;

public interface DeviceTypeService {

    List<DeviceType> listAll();

    DeviceType getById(Long id);

    DeviceType create(DeviceType deviceType);

    DeviceType update(Long id, DeviceType deviceType);

    void delete(Long id);
}
