package com.zwx.tunnel.dto;

import lombok.Data;

@Data
public class UserCreateDTO {
    private String username;
    private String password;
    private Long roleId;
}
