package com.distributed.systems.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.distributed.systems.DTO.API_RESPONSE.ApiRes;
import com.distributed.systems.DTO.Login.LoginReq;
import com.distributed.systems.services.LoginService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RequestMapping("/api")
@RestController
public class LoginController {
    private LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/login")
    public ResponseEntity<?> loginUser(@Valid @RequestBody LoginReq loginReq) {
        ApiRes<?> res = loginService.LoginUser(loginReq.email(), loginReq.password());
        return ResponseEntity.status(HttpStatus.OK).body(res);
    }

}
