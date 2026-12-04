package com.Distro.sys.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Distro.sys.DTO.LoginReq;
import com.Distro.sys.services.LoginService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/login-user")
public class LoginController {
    private LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping
    public ResponseEntity<?> LoginUser(@Valid @RequestBody LoginReq loginReq) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(loginService.LoginUser(loginReq.getEmail(), loginReq.getPassword()));
    }
}
