package com.zwx.tunnel.controller;

import com.zwx.tunnel.common.result.Result;
import com.zwx.tunnel.dto.UserCreateDTO;
import com.zwx.tunnel.dto.UserUpdateDTO;
import com.zwx.tunnel.entity.User;
import com.zwx.tunnel.service.RoleService;
import com.zwx.tunnel.service.UserService;
import com.zwx.tunnel.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @GetMapping("/list")
    public Result<List<UserVO>> listAll() {
        List<UserVO> data = userService.listAll().stream()
                .map(this::toUserVO)
                .collect(Collectors.toList());
        return Result.success(data);
    }

    @GetMapping("/{id}")
    public Result<UserVO> getById(@PathVariable Long id) {
        return Result.success(toUserVO(userService.getById(id)));
    }

    @GetMapping("/username/{username}")
    public Result<UserVO> getByUsername(@PathVariable String username) {
        return Result.success(toUserVO(userService.getByUsername(username)));
    }

    @PostMapping
    public Result<UserVO> create(@RequestBody UserCreateDTO dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        user.setRoleId(dto.getRoleId());
        return Result.success(toUserVO(userService.create(user)));
    }

    @PutMapping("/{id}")
    public Result<UserVO> update(@PathVariable Long id, @RequestBody UserUpdateDTO dto) {
        User existing = userService.getById(id);
        existing.setUsername(dto.getUsername());
        existing.setPassword(dto.getPassword());
        existing.setRoleId(dto.getRoleId());
        return Result.success(toUserVO(userService.update(id, existing)));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return Result.success();
    }

    private UserVO toUserVO(User user) {
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        if (user.getRoleId() != null) {
            try {
                vo.setRoleName(roleService.getById(user.getRoleId()).getRoleName());
            } catch (RuntimeException e) {
                vo.setRoleName(null);
            }
        }
        return vo;
    }
}
