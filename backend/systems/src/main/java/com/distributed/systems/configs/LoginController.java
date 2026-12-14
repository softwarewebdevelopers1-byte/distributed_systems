package com.distributed.systems.configs;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@RequestMapping("/api")
@RestController
public class LoginController {

    public LoginController() {
    }

    @GetMapping("/login")
    public ResponseEntity<?> loginUser() {
        return ResponseEntity.status(HttpStatus.OK).body("User logged in");
    }

}
