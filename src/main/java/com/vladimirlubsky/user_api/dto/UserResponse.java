package com.vladimirlubsky.user_api.dto;

import java.util.UUID;

public class UserResponse {
    private UUID id;
    private String fio;
    private String phoneNumber;
    private String avatar;
    private RoleDto role;

    public UserResponse() {
    }

    public UserResponse(UUID id, String fio, String phoneNumber, String avatar, RoleDto role) {
        this.id = id;
        this.fio = fio;
        this.phoneNumber = phoneNumber;
        this.avatar = avatar;
        this.role = role;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getFio() {
        return fio;
    }

    public void setFio(String fio) {
        this.fio = fio;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public RoleDto getRole() {
        return role;
    }

    public void setRole(RoleDto role) {
        this.role = role;
    }
}
