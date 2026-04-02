package com.zwx.tunnel.repository;

import com.zwx.tunnel.entity.MaintenanceTask;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MaintenanceTaskRepository extends JpaRepository<MaintenanceTask, Long> {
    Optional<MaintenanceTask> findByAlarmId(Long alarmId);
}
