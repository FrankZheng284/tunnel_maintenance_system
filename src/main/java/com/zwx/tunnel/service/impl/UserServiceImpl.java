package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.entity.User;
import com.zwx.tunnel.repository.UserRepository;
import com.zwx.tunnel.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<User> listAll() {
        return userRepository.findAll();
    }

    @Override
    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));
    }

    @Override
    public User getByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }

    @Override
    public User create(User user) {
        return userRepository.save(user);
    }

    @Override
    public User update(Long id, User user) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));

        existing.setUsername(user.getUsername());
        existing.setPassword(user.getPassword());
        existing.setRealName(user.getRealName());
        existing.setRoleId(user.getRoleId());
        existing.setPhone(user.getPhone());
        existing.setEmail(user.getEmail());
        existing.setStatus(user.getStatus());
        existing.setCreateTime(user.getCreateTime());
        existing.setUpdateTime(user.getUpdateTime());

        return userRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));
        userRepository.delete(existing);
    }
}
