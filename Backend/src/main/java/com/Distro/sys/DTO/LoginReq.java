package com.Distro.sys.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginReq {
    @Email(message = "mulformed email format")
    @NotBlank(message = "email is required")
    private String email;
    @NotBlank(message = "password is required")
    private String password;

    public LoginReq(String password, String email) {
        this.email = email;
        this.password = password;
    }

    // setters
    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // getters
    public String getEmail() {
        return this.email;
    }

    public String getPassword() {
        return this.password;
    }

}
