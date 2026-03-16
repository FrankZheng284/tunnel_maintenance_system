package com.zwx.tunnel.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "sensor_data")
public class SensorData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long deviceId;

    private Double temperature;

    private Double humidity;

    private Double coValue;

    private LocalDateTime dataTime;

    private LocalDateTime createTime;

}
