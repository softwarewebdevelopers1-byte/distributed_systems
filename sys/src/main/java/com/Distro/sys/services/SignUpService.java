package com.Distro.sys.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Distro.sys.DTO.SignUpRes;
import com.Distro.sys.enums.ExceptionsMessages;
import com.Distro.sys.enums.SuccessMessages;
import com.Distro.sys.errors.UserAlreadyExistsException;
import com.Distro.sys.models.UserModel;
import com.Distro.sys.repositories.UserRepo;

@Service
public class SignUpService {
    private UserRepo userRepo;
    private PasswordEncoder passwordEncoder;

    public SignUpService(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public SignUpService() {
    }

    @Transactional
    public SignUpRes SignUpUser(String email, String Password) {
        if (userRepo.existsByEmail(email)) {
            throw new UserAlreadyExistsException(ExceptionsMessages.UserAlreadyExists.toString());
        }
        UserModel userModel = new UserModel();
        String hashedPassword = passwordEncoder.encode(Password);
        userModel.setEmail(email);
        userModel.setPasswordHash(hashedPassword);
        return new SignUpRes(SuccessMessages.USER_CREATED.toString());

    }

}
