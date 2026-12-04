package com.Distro.sys.DTO;

public class LoginRes {
    private String email;
    private String token;

    public LoginRes(String email, String token) {
        this.email = email;
        this.token = token;
    }

    public LoginRes() {
    }

    // setters
    public void setEmail(String email) {
        this.email = email;
    }

    public void setToken(String token) {
        this.token = token;
    }

    // getters
    public String getEmail() {
        return this.email;
    }

    public String getToken() {
        return this.token;
    }
}
