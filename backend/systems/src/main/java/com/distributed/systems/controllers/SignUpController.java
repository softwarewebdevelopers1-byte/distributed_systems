package com.distributed.systems.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.distributed.systems.DTO.API_RESPONSE.ApiRes;
import com.distributed.systems.DTO.SignUp.SignUpUserDto;
import com.distributed.systems.services.SignUpService;

import jakarta.validation.Valid;

@RequestMapping("/signup")
@RestController
public class SignUpController {
    private SignUpService signUpService;

    public SignUpController(SignUpService signUpService) {
        this.signUpService = signUpService;
    }

    @PostMapping
    public ResponseEntity<?> signUpUser(@Valid @RequestBody SignUpUserDto signUpUserDto) {
        signUpService.SignUpUser(signUpUserDto.email(), signUpUserDto.password());
        ApiRes<?> res = new ApiRes<>();
        res.setMessage("user" + " " + signUpUserDto.email().trim().toLowerCase() + " " + "created");
        return ResponseEntity.status(HttpStatus.OK).body(
                res);

    }
}
