package com.distributed.systems.DTO.Login;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginReq(
        @Email(message = "must be a well formed email address") @NotBlank(message = "email field cannot be empty") String email,
        @NotBlank(message = "password field cannot be empty") String password) {

}
