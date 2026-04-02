package com.zwx.tunnel.vo;

import lombok.Data;

@Data
public class AlarmVO {
    private Long id;
    private String deviceName;
    private String alarmType;
    private String status;
    private String time;
}
