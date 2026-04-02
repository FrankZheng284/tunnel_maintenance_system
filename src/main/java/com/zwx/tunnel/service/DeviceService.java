package com.zwx.tunnel.service;

import com.zwx.tunnel.entity.Device;

import java.util.List;

public interface DeviceService {

    List<Device> listAll();

    Device getById(Long id);

    Device create(Device device);

    Device update(Long id, Device device);

    void delete(Long id);
}
