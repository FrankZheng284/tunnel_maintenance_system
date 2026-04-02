package com.zwx.tunnel.service;

import com.zwx.tunnel.entity.Role;

import java.util.List;

public interface RoleService {

    List<Role> listAll();

    Role getById(Long id);

    Role create(Role role);

    Role update(Long id, Role role);

    void delete(Long id);
}
