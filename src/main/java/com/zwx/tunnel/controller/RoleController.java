package com.zwx.tunnel.controller;

import com.zwx.tunnel.common.result.Result;
import com.zwx.tunnel.dto.RoleDTO;
import com.zwx.tunnel.entity.Role;
import com.zwx.tunnel.service.RoleService;
import com.zwx.tunnel.vo.RoleVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping("/list")
    public Result<List<RoleVO>> listAll() {
        List<RoleVO> data = roleService.listAll().stream()
                .map(this::toRoleVO)
                .collect(Collectors.toList());
        return Result.success(data);
    }

    @GetMapping("/{id}")
    public Result<RoleVO> getById(@PathVariable Long id) {
        return Result.success(toRoleVO(roleService.getById(id)));
    }

    @PostMapping
    public Result<RoleVO> create(@RequestBody RoleDTO dto) {
        Role role = new Role();
        role.setRoleName(dto.getRoleName());
        return Result.success(toRoleVO(roleService.create(role)));
    }

    @PutMapping("/{id}")
    public Result<RoleVO> update(@PathVariable Long id, @RequestBody RoleDTO dto) {
        Role existing = roleService.getById(id);
        existing.setRoleName(dto.getRoleName());
        return Result.success(toRoleVO(roleService.update(id, existing)));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        roleService.delete(id);
        return Result.success();
    }

    private RoleVO toRoleVO(Role role) {
        RoleVO vo = new RoleVO();
        vo.setId(role.getId());
        vo.setRoleName(role.getRoleName());
        return vo;
    }
}
