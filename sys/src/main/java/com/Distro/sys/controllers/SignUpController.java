package com.Distro.sys.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Distro.sys.DTO.SignUpReq;
import com.Distro.sys.DTO.SignUpRes;
import com.Distro.sys.services.SignUpService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/sign-user")
public class SignUpController {
    private SignUpService signUpService;

    public SignUpController(SignUpService signUpService) {
        this.signUpService = signUpService;
    }

    public SignUpController() {
    }

    @PostMapping
    public ResponseEntity<?> SignUpUser(@Valid @RequestBody SignUpReq signUpReq) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(signUpService.SignUpUser(signUpReq.getEmail(), signUpReq.getPassword()));
    }
}
