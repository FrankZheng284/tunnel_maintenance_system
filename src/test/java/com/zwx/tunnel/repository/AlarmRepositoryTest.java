package com.zwx.tunnel.repository;

import com.zwx.tunnel.entity.Alarm;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlConfig;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(scripts = "/test-data.sql", config = @SqlConfig(encoding = "UTF-8"))
class AlarmRepositoryTest {

    @Autowired
    private AlarmRepository alarmRepository;

    @Test
    void saveShouldPersistAlarmCoreFields() {
        LocalDateTime now = LocalDateTime.now();
        Long deviceId = 1L;

        Alarm alarm = new Alarm();
        alarm.setDeviceId(deviceId);
        alarm.setSensorDataId(null);
        alarm.setAlarmType("CO");
        alarm.setAlarmLevel(3);
        alarm.setAlarmMessage("CO value exceeded threshold");
        alarm.setStatus(1);
        alarm.setCreateTime(now);

        Alarm saved = alarmRepository.saveAndFlush(alarm);
        Alarm reloaded = alarmRepository.findById(saved.getId()).orElseThrow();

        assertNotNull(saved.getId());
        assertEquals("CO", reloaded.getAlarmType());
        assertEquals(3, reloaded.getAlarmLevel());
        assertEquals(1, reloaded.getStatus());
        assertEquals(deviceId, reloaded.getDeviceId());
    }
}
