package com.zwx.tunnel.dto;

import lombok.Data;

@Data
public class SensorDataDTO {
    private Long deviceId;
    private Double temperature;
    private Double humidity;
    private Double co;
}
