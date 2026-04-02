package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.entity.Role;
import com.zwx.tunnel.repository.RoleRepository;
import com.zwx.tunnel.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public List<Role> listAll() {
        return roleRepository.findAll();
    }

    @Override
    public Role getById(Long id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found: " + id));
    }

    @Override
    public Role create(Role role) {
        return roleRepository.save(role);
    }

    @Override
    public Role update(Long id, Role role) {
        Role existing = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found: " + id));

        existing.setRoleName(role.getRoleName());
        existing.setRoleCode(role.getRoleCode());
        existing.setDescription(role.getDescription());
        existing.setCreateTime(role.getCreateTime());
        existing.setUpdateTime(role.getUpdateTime());

        return roleRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        Role existing = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found: " + id));
        roleRepository.delete(existing);
    }
}
