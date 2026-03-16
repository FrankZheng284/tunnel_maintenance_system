package com.zwx.tunnel.repository;

import com.zwx.tunnel.entity.Alarm;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlarmRepository extends JpaRepository<Alarm, Long> {
}
