package com.distributed.systems.DTO.SignUp;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SignUpUserDto(
        @Email(message = "malformed email format") @NotBlank(message = "email field cannot be empty") String email,
        @NotNull(message = "password field cannot be empty") @Size(min = 8, message = "minimum size of 8 charactes is required in password field") String password) {

}
