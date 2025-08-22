package com.springBoot.springBootWithH2DB.User.Service;

import com.springBoot.springBootWithH2DB.User.Entity.Role;
import com.springBoot.springBootWithH2DB.User.Entity.Users;
import com.springBoot.springBootWithH2DB.User.Repository.UsersDetailRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminUsersInitializser {

    @Bean
    public CommandLineRunner createAdminUser(UsersDetailRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                Users admin = new Users();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123")); // Securely store password
                admin.setRole(Role.ADMIN);

                userRepository.save(admin);
                System.out.println("Default admin user created!");
            }
            if (userRepository.findByUsername("user").isEmpty()) {
                Users admin = new Users();
                admin.setUsername("user");
                admin.setPassword(passwordEncoder.encode("user1234")); // Securely store password
                admin.setRole(Role.USER);

                userRepository.save(admin);
                System.out.println("Default user created!");
            }
        };
    }
}
