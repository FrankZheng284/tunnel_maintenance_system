package com.zwx.tunnel.vo;

import lombok.Data;

@Data
public class SensorDataVO {
    private Long id;
    private Long deviceId;
    private Double temperature;
    private Double humidity;
    private Double co;
    private String timestamp;
}
