package com.zwx.tunnel.service;

import com.zwx.tunnel.entity.User;

import java.util.List;

public interface UserService {

    List<User> listAll();

    User getById(Long id);

    User getByUsername(String username);

    User create(User user);

    User update(Long id, User user);

    void delete(Long id);
}
