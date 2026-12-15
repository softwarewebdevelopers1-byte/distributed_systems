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

    @ExceptionHandler(UserExistsException.class)
    public ResponseEntity<?> userExists() {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new UserResp(ApplicationErr.USER_ALREADY_EXISTS.name(), HttpStatus.CONFLICT));
    }

    @ExceptionHandler(UserNotFound.class)
    public ResponseEntity<?> userNotFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new UserResp(ApplicationErr.USER_NOT_FOUND.name(), HttpStatus.NOT_FOUND));
    }
}
