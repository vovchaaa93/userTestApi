package com.vladimirlubsky.user_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class UserRequest {

    @NotBlank (message = "Требуется ФИО")
    private String fio;

    @Pattern(regexp = "^\\+?[1-9]\\d{1,14}$", message = "Невалидный формат телефона")
    private String phoneNumber;

    @Pattern(regexp = "^(https?://)?([\\da-z.-]+)\\.([a-z.]{2,6})[/\\w .-]*/?$",
            message = "Невалидный URL аватара")
    private String avatar;

    @NotBlank (message = "Требуется роль")
    private String roleName;

    public UserRequest() {
    }

    public UserRequest(String fio, String phoneNumber, String avatar, String roleName) {
        this.fio = fio;
        this.phoneNumber = phoneNumber;
        this.avatar = avatar;
        this.roleName = roleName;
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

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
}
