package com.springBoot.springBootWithH2DB.User.Controller;

import com.springBoot.springBootWithH2DB.User.Entity.RegisterUserRequest;
import com.springBoot.springBootWithH2DB.User.Entity.RegisterUserResponse;
import com.springBoot.springBootWithH2DB.User.Entity.Role;
import com.springBoot.springBootWithH2DB.User.Service.RegisterUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class RegisterUserController {

    private final RegisterUserService registerUserService;

    public RegisterUserController(RegisterUserService registerUserService) {
        this.registerUserService = registerUserService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponse> registerUser(@RequestBody RegisterUserRequest registerUserRequest) {
        registerUserRequest.setRole(Role.USER);
        RegisterUserResponse registerUserResponse = registerUserService.registerUser(registerUserRequest);
        return ResponseEntity.ok(registerUserResponse);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/create")
    public ResponseEntity<RegisterUserResponse> registerByAdmin(@RequestBody RegisterUserRequest registerUserRequest){
        RegisterUserResponse registerUserResponse = registerUserService.registerUser(registerUserRequest);
        return ResponseEntity.ok(registerUserResponse);
    }}
