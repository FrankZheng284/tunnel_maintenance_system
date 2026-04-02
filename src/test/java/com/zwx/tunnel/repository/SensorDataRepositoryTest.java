package com.zwx.tunnel.repository;

import com.zwx.tunnel.entity.SensorData;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlConfig;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(scripts = "/test-data.sql", config = @SqlConfig(encoding = "UTF-8"))
class SensorDataRepositoryTest {

    @Autowired
    private SensorDataRepository sensorDataRepository;

    @Test
    void saveShouldPersistCoValueAndTimeFields() {
        LocalDateTime now = LocalDateTime.now();
        SensorData data = new SensorData();
        data.setDeviceId(1L);
        data.setTemperature(32.5);
        data.setHumidity(66.6);
        data.setCoValue(450.2);
        data.setDataTime(now);
        data.setCreateTime(now);

        SensorData saved = sensorDataRepository.saveAndFlush(data);
        SensorData reloaded = sensorDataRepository.findById(saved.getId()).orElseThrow();

        assertNotNull(saved.getId());
        assertEquals(450.2, reloaded.getCoValue());
        assertEquals(32.5, reloaded.getTemperature());
        assertTrue(reloaded.getDataTime() != null);
    }
}
