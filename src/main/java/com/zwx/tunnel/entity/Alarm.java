package com.zwx.tunnel.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "alarm")
public class Alarm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long deviceId;

    private Long sensorDataId;

    private String alarmType;

    private Integer alarmLevel;

    private String alarmMessage;

    private Integer status;

    private LocalDateTime createTime;

    private LocalDateTime resolveTime;

}
