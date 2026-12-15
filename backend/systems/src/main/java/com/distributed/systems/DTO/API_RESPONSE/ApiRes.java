package com.distributed.systems.DTO.API_RESPONSE;

import org.springframework.http.HttpStatus;

public class ApiRes<T> {
    String message;
    T data;
    String token;

    HttpStatus status;

    public ApiRes() {
    }

    public ApiRes(String message) {
    }

    public ApiRes(T data) {
    }

    public ApiRes(HttpStatus status) {
    }

    public ApiRes(HttpStatus status, String token) {
    }

    public ApiRes(HttpStatus status, String token, String message) {
    }

    public ApiRes(HttpStatus status, String token, T data) {
    }

    public ApiRes(HttpStatus status, String token, T data, String message) {
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public void setData(T data) {
        this.data = data;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public String getToken() {
        return token;
    }

    public T getData() {
        return data;
    }

}
