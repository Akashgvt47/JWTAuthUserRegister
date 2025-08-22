package com.springBoot.springBootWithH2DB.User.Controller;

import com.springBoot.springBootWithH2DB.User.Entity.UserEntity;
import com.springBoot.springBootWithH2DB.User.Repository.UserRepository;
import com.springBoot.springBootWithH2DB.User.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public ResponseEntity<List<UserEntity>> allUsersDetails() {
        return ResponseEntity.ok(userService.getAllUsersDetails());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('USERS_READ')")
    public ResponseEntity<UserEntity> userDetailById(@PathVariable Long id) {
        return userService.getUserDetailById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    @PreAuthorize("hasAuthority('USERS_WRITE')")
    public ResponseEntity<UserEntity> addUserData(@RequestBody UserEntity user) {
        UserEntity savedUser = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<UserEntity> updateUserDetail(@PathVariable Long id, @RequestBody UserEntity user) {
        return userService.updateUserDetail(id, user)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('USERS_DELETE')")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        boolean deleted = userService.deleteUser(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/divide")
    public ResponseEntity<?> Divide(@RequestParam int a, @RequestParam int b) {
        try {
            int result = b / a;
            return ResponseEntity.ok("Result: " + result);
        } catch (ArithmeticException e) {
            return ResponseEntity.badRequest().body("Error divison by zero not allowed");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something error " + e.getMessage());
        }
    }

    @PostMapping("/adddata")
    public ResponseEntity<String> addData(@RequestBody UserEntity user){
        try{
            userRepository.save(user);
            return ResponseEntity.status(HttpStatus.CREATED).body("user created sucessfully");
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("something error"+e.getMessage());
        }
    }

    @GetMapping("/defaulttest")
    public String getFoos(@RequestParam(defaultValue = "test") String id) {
        return "ID: " + id;
    }

    @GetMapping("/default")
    public String getDefault(Principal principal) {
        return "Logged in user: " + principal.getName();
    }

}
