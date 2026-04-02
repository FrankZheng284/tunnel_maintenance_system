package com.zwx.tunnel.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlConfig;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Sql(scripts = "/test-data.sql", config = @SqlConfig(encoding = "UTF-8"))
class TestDataSqlScriptTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void testDataScriptShouldLoadAllTables() {
        assertTrue(count("role") > 0);
        assertTrue(count("device_type") > 0);
        assertTrue(count("device") > 0);
        assertTrue(count("user") > 0);
        assertTrue(count("sensor_data") > 0);
        assertTrue(count("alarm") > 0);
        assertTrue(count("maintenance_task") > 0);
        assertTrue(count("maintenance_record") > 0);
        assertTrue(count("ai_analysis_result") > 0);
    }

    private long count(String table) {
        Long value = jdbcTemplate.queryForObject("select count(*) from " + table, Long.class);
        return value == null ? 0L : value;
    }
}
