package com.vladimirlubsky.user_api.dto;

import java.util.UUID;

public class RoleDto {

    private UUID id;
    private String roleName;

    public RoleDto() {
    }

    public RoleDto(UUID id, String roleName) {
        this.id = id;
        this.roleName = roleName;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }


}
