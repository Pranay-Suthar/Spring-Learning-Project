package com.ultima.maxima.controller;

import com.ultima.maxima.dto.PasswordChangeRequest;
import com.ultima.maxima.dto.UserUpdateRequest;
import com.ultima.maxima.entity.User;
import com.ultima.maxima.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@Tag(name = "2. User APIs", description = "APIs for Get, Update and Delete users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PreAuthorize("#username == authentication.name")
    @GetMapping("/{username}")
    @Operation(summary = "Get user by username")
    public ResponseEntity<User> getUserByUsername(@PathVariable String username) {
        User userInDB = service.findByUsername(username);
        if (userInDB != null) {
            return new ResponseEntity<>(userInDB, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PreAuthorize("#username == authentication.name")
    @PutMapping("/{username}")
    @Operation(summary = "Update user")
    public ResponseEntity<User> updateUser(@PathVariable String username, @RequestBody UserUpdateRequest userUpdateRequest) {
        User userInDB = service.findByUsername(username);

        if (userInDB == null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        userInDB.setUsername(userUpdateRequest.getUsername());

        service.saveUser(userInDB);
        return new ResponseEntity<>(userInDB, HttpStatus.OK);
    }

    @PreAuthorize("#username == authentication.name")
    @PutMapping("/{username}/password")
    @Operation(summary = "Change Password")
    public ResponseEntity<?> changePassword(@PathVariable String username, @RequestBody PasswordChangeRequest request){

        User userInDB = service.findByUsername(username);

        if (!service.verifyPassword(username, request.getOldPassword())){
            return new ResponseEntity<>("Wrong Password!!!!!!!!", HttpStatus.UNAUTHORIZED);
        }

        userInDB.setPassword(new BCryptPasswordEncoder().encode(request.getNewPassword()));
        service.saveUser(userInDB);

        return new ResponseEntity<>("Password Changed Successfully!!!!", HttpStatus.OK);
    }

    @PreAuthorize("#username == authentication.name")
    @DeleteMapping("/{username}")
    @Operation(summary = "Delete User")
    public ResponseEntity<String> deleteUser(@PathVariable String username){

        User userInDB = service.findByUsername(username);

        if (userInDB == null){
            return new ResponseEntity<>("User Not Found!!!!!!!", HttpStatus.NOT_FOUND);
        } else {
            service.deleteById(userInDB.getId());
            return new ResponseEntity<>("User Deleted Successfully!!!!!!!!", HttpStatus.OK);
        }

    }
}
