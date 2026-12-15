package com.distributed.systems.services;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.distributed.systems.errors.UserExistsException;
import com.distributed.systems.models.UserModel;
import com.distributed.systems.repositories.UserRepo;

@Service
public class SignUpService {
    private UserRepo userRepo;
    private BCryptPasswordEncoder passwordEncoder;

    public SignUpService(UserRepo userRepo, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = bCryptPasswordEncoder;
    }

    @Transactional
    public void SignUpUser(String email, String password) {
        if (userRepo.existsByEmail(email)) {
            throw new UserExistsException();
        }
        UserModel newUser = toUserModel(email, password);
        userRepo.save(newUser);
    }

    private UserModel toUserModel(String email, String password) {
        UserModel userModel = new UserModel();
        String hashedPassword = passwordEncoder.encode(password);
        userModel.setEmail(email);
        userModel.setPassword(hashedPassword);
        return userModel;
    }

}
