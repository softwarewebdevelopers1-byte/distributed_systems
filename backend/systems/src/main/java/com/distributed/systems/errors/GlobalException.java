package com.distributed.systems.errors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.distributed.systems.enums.ApplicationErr;

@RestControllerAdvice
public class GlobalException {
    private record UserResp(String message, HttpStatus status) {
    }

    @ExceptionHandler(UnauthenticatedUser.class)
    public ResponseEntity<?> UnauthenticatedUser() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                new UserResp(
                        ApplicationErr.UNAUTHENTICATED_USER.name(),
                        HttpStatus.UNAUTHORIZED));
    }
}
