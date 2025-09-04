package com.vladimirlubsky.user_api.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table (name = "roles")
public class Role {

    @Id
    @GeneratedValue(generator = "UUID")
    @Column (name = "uuid", updatable = false, nullable = false)
    private UUID id;

    @Column (name = "role_name", nullable = false, unique = true)
    private String roleName;

    public Role() {
    }

    public Role(UUID id, String roleName) {
        this.id = id;
        this.roleName = roleName;
    }

    public UUID getId() {
        return id;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
}
