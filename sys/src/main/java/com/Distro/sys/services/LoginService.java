package com.Distro.sys.services;

import org.springframework.stereotype.Service;
import com.Distro.sys.DTO.LoginRes;
import com.Distro.sys.enums.ExceptionsMessages;
import com.Distro.sys.errors.UserNotFoundException;
import com.Distro.sys.projections.LoginProjection;
import com.Distro.sys.repositories.UserRepo;

@Service
public class LoginService {
    private final UserRepo userRepo;

    public LoginService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public LoginRes LoginUser(String email, String Password) {
        LoginProjection loginProjection = userRepo.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(ExceptionsMessages.UserNotFound.toString()));

        LoginRes res = new LoginRes();
        res.setEmail(loginProjection.email());
        res.setPassword(loginProjection.password());
        ;
        return res;
    }

}
