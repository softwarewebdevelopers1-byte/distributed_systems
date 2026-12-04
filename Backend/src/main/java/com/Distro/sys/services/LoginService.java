package com.Distro.sys.services;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.Distro.sys.DTO.LoginRes;
import com.Distro.sys.enums.ExceptionsMessages;
import com.Distro.sys.errors.UserNotFoundException;
import com.Distro.sys.projections.LoginProjection;
import com.Distro.sys.repositories.UserRepo;
import com.Distro.sys.security.jwt.Jwt;

@Service
public class LoginService {
    private UserRepo userRepo;
    private PasswordEncoder passwordEncoder;
    private Jwt jwtService;

    public LoginService(UserRepo userRepo, @Qualifier("PassBcrypt") PasswordEncoder passwordEncoder, Jwt jwt) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        jwtService = jwt;
    }

    public LoginRes LoginUser(String email, String Password) {
        LoginProjection loginProjection = userRepo.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(ExceptionsMessages.UserNotFound.toString()));
        if (!passwordEncoder.matches(Password, loginProjection.passwordHash())) {
            throw new UserNotFoundException(ExceptionsMessages.UserNotFound.toString());
        }

        LoginRes res = new LoginRes();
        String token = jwtService.GenerateJwtAccessToken(loginProjection.email());
        res.setEmail(loginProjection.email());
        res.setToken(token);
        ;
        ;
        return res;
    }

}
