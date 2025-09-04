package com.vladimirlubsky.user_api.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table (name = "users")
public class User {

    @Id
    @GeneratedValue (generator = "UUID")
    @Column (name = "uuid", updatable = false, nullable = false)
    private UUID id;

    @Column (name = "fio", nullable = false)
    private String fio;

    @Column (name = "phone_number")
    private String phoneNumber;

    @Column (name = "avatar")
    private String avatar;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "role_id", referencedColumnName = "uuid")
    private Role role;

    public User() {
    }

    public User(UUID id, String fio, String phoneNumber, String avatar, Role role) {
        this.id = id;
        this.fio = fio;
        this.phoneNumber = phoneNumber;
        this.avatar = avatar;
        this.role = role;
    }

    public UUID getId() {
        return id;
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

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
