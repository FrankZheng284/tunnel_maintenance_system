package com.zwx.tunnel.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "device")
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String deviceName;

    private String deviceCode;

    private Long deviceTypeId;

    private String location;

    private Integer status;

    private LocalDateTime installTime;

    private LocalDateTime lastMaintenanceTime;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

}