package com.Distro.sys.services;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.Distro.sys.DTO.LoginRes;
import com.Distro.sys.enums.ExceptionsMessages;
import com.Distro.sys.errors.UserNotFoundException;
import com.Distro.sys.projections.LoginProjection;
import com.Distro.sys.repositories.UserRepo;

@Service
public class LoginService {
    private UserRepo userRepo;
    private PasswordEncoder passwordEncoder;

    public LoginService(UserRepo userRepo, @Qualifier("PassBcrypt") PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public LoginRes LoginUser(String email, String Password) {
        LoginProjection loginProjection = userRepo.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(ExceptionsMessages.UserNotFound.toString()));
        if (!passwordEncoder.matches(loginProjection.password(), Password)) {
            throw new UserNotFoundException(ExceptionsMessages.UserNotFound.toString());
        }

        LoginRes res = new LoginRes();
        res.setEmail(loginProjection.email());
        res.setPassword(loginProjection.password());
        ;
        return res;
    }

}
