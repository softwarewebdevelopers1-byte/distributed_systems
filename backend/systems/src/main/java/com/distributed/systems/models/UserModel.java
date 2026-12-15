package com.distributed.systems.models;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

import com.distributed.systems.enums.UserRoles;
import com.github.f4b6a3.uuid.UuidCreator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class UserModel {

    @Id
    @Column(name = "id")
    UUID id;

    @Column(name = "email")
    String email;

    @Column(name = "password")
    String password;

    @Column(name = "created_at")
    Instant createdAt;

    @Column(name = "deleted_at")
    Instant deletedAt;

    @Column(name = "user_roles")
    @Enumerated(EnumType.STRING)
    Set<UserRoles> userRoles;

    @PrePersist
    private void persistData() {
        if (id == null) {
            this.id = UuidCreator.getTimeOrdered();
        }
        if (createdAt == null) {
            this.createdAt = Instant.now();
        }
        if (userRoles == null) {
            this.userRoles = Set.of(UserRoles.USER);
        }
    }

    // setters and getters
    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setDeletedAt(Instant date) {
        this.deletedAt = date;
    }

    public void setRoles(Set<UserRoles> roles) {
        this.userRoles = roles;
    }

    public String getEmail() {
        return this.email;
    }

    public String getPassword() {
        return this.password;
    }

    public Instant getDeletedAt() {
        return this.deletedAt;
    }

    public Set<UserRoles> getRoles() {
        return userRoles;
    }
}
