package com.zwx.tunnel.repository;

import com.zwx.tunnel.entity.User;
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
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void findByUsernameShouldReturnUserWhenExists() {
        Optional<User> found = userRepository.findByUsername("admin");

        assertTrue(found.isPresent());
        assertEquals("admin", found.get().getUsername());
        assertEquals(1L, found.get().getRoleId());
    }

    @Test
    void findByUsernameShouldReturnEmptyWhenNotExists() {
        Optional<User> found = userRepository.findByUsername("not_exists_" + UUID.randomUUID());
        assertTrue(found.isEmpty());
    }
}
