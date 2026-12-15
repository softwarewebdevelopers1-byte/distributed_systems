package com.distributed.systems.errors;

import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.distributed.systems.enums.ApplicationErr;

import io.jsonwebtoken.MalformedJwtException;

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

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> MethodArgumentNotValidExceptionHandler(
            MethodArgumentNotValidException methodArgumentNotValidException) {
        HashMap<String, String> err = new HashMap<>();
        methodArgumentNotValidException.getAllErrors().forEach(e -> {
            String fieldErr = e.getDefaultMessage();
            err.put("error", fieldErr);
        });
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                err);
    }

    @ExceptionHandler(MalformedJwtException.class)
    public ResponseEntity<?> MalformedJwtExceptionHandler(MalformedJwtException malformedJwtException) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                new UserResp(malformedJwtException.getMessage(), HttpStatus.UNAUTHORIZED));
    }
}
