package com.ultima.maxima.controller;

import com.ultima.maxima.entity.User;
import com.ultima.maxima.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@Tag(name = "ADMIN APIs", description = "APIs to get all users and create Admin")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/all-users")
    @Operation(summary = "Get all users")
    public ResponseEntity<?> getAllUsers(){
        List<User> allUsers = userService.getAll();

        if (allUsers != null && !allUsers.isEmpty()){
            return new ResponseEntity<>(allUsers, HttpStatus.OK);
        }
        return new ResponseEntity<>("Users Not Found", HttpStatus.NOT_FOUND);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create-admin")
    @Operation(summary = "Create Admin from existing user")
    public ResponseEntity<?> createAdmin(@RequestBody User user){

        userService.saveUserAsAdmin(user);

        return new ResponseEntity<>(user, HttpStatus.CREATED);

    }
}
