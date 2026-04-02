package com.zwx.tunnel.repository;

import com.zwx.tunnel.entity.MaintenanceTask;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlConfig;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Sql(scripts = "/test-data.sql", config = @SqlConfig(encoding = "UTF-8"))
class MaintenanceTaskRepositoryTest {

    @Autowired
    private MaintenanceTaskRepository maintenanceTaskRepository;

    @Test
    void findByAlarmIdShouldReturnTaskWhenExists() {
        Optional<MaintenanceTask> found = maintenanceTaskRepository.findByAlarmId(1L);

        assertTrue(found.isPresent());
        assertEquals(1L, found.get().getAlarmId());
    }

    @Test
    void findByAlarmIdShouldReturnEmptyWhenNotExists() {
        Optional<MaintenanceTask> found =
                maintenanceTaskRepository.findByAlarmId(Math.abs(UUID.randomUUID().getMostSignificantBits()));
        assertTrue(found.isEmpty());
    }
}
