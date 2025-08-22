package com.springBoot.springBootWithH2DB.User.Service;

import com.springBoot.springBootWithH2DB.User.Entity.RegisterUserRequest;
import com.springBoot.springBootWithH2DB.User.Entity.RegisterUserResponse;
import com.springBoot.springBootWithH2DB.User.Entity.Users;
import com.springBoot.springBootWithH2DB.User.Repository.UsersDetailRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegisterUserService {

    private final UsersDetailRepository usersDetailRepository;

    private final PasswordEncoder passwordEncoder;

    public RegisterUserService(UsersDetailRepository usersDetailRepository, PasswordEncoder passwordEncoder) {
        this.usersDetailRepository = usersDetailRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public RegisterUserResponse registerUser(RegisterUserRequest registerUserRequest) {
        // todo check user is already present
        if (usersDetailRepository.findByUsername(registerUserRequest.getUsername()).isPresent()) {
            throw new RuntimeException("User Already Exist");
        } // todo encode password
        // todo save user
        Users users = new Users();
        users.setUsername(registerUserRequest.getUsername());
        users.setRole(registerUserRequest.getRole());
        users.setPassword(passwordEncoder.encode(registerUserRequest.getPassword()));
        Users savedUser = usersDetailRepository.save(users);
        return new RegisterUserResponse(savedUser.getId(), savedUser.getUsername(), savedUser.getRole().name());
    }
}
