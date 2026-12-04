package com.Distro.sys.DTO;

public class SignUpReq {

    private String email;
    private String password;

    public SignUpReq(String password, String email) {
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
