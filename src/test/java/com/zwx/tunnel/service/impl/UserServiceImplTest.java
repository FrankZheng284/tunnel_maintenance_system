package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.entity.User;
import com.zwx.tunnel.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void getByUsernameShouldThrowWhenNotFound() {
        when(userRepository.findByUsername("u1")).thenReturn(Optional.empty());
        RuntimeException ex = assertThrows(RuntimeException.class, () -> userService.getByUsername("u1"));
        assertEquals("User not found: u1", ex.getMessage());
    }

    @Test
    void updateShouldCopyFieldsAndSave() {
        User existing = new User();
        existing.setId(1L);
        User request = new User();
        request.setUsername("new");
        request.setPassword("p");
        request.setRoleId(2L);
        when(userRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(userRepository.save(any(User.class))).thenAnswer(i -> i.getArgument(0));

        User saved = userService.update(1L, request);
        assertEquals("new", saved.getUsername());
        assertEquals("p", saved.getPassword());
        assertEquals(2L, saved.getRoleId());
        verify(userRepository).save(existing);
    }
}
