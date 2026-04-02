package com.zwx.tunnel.dto;

import lombok.Data;

@Data
public class DeviceCreateDTO {
    private String name;
    private Long typeId;
    private String location;
}
