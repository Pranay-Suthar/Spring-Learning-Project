package com.ultima.maxima.controller;

import com.ultima.maxima.entity.User;
import com.ultima.maxima.service.userService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class userController {

    private final userService service;

    public userController(userService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> list = service.getAll();
        if (list != null && !list.isEmpty()){
            return new ResponseEntity<>(list, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        try {
            service.saveEntry(user);
            return new ResponseEntity<>(user, HttpStatus.CREATED);
        } catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

//    @GetMapping("/id/{id}")
//    public ResponseEntity<journalEntry> getJournalEntryById(@PathVariable Long id){
//        Optional<journalEntry> journalEntry = service.findById(id);
//        if (journalEntry.isPresent()){
//            return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
//        }
//        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }

//    @DeleteMapping
//    public ResponseEntity<?> deleteUser(@RequestBody User user){
//        if (service.findById(id).isPresent()){
//            service.deleteById(id);
//            return new ResponseEntity<>(HttpStatus.ACCEPTED);
//        } else {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//
//    }

    @GetMapping("/{username}")
    public ResponseEntity<User> getUserByUsername(@PathVariable String username) {
        User user = service.findByUserName(username);
        if (user != null) {
            return new ResponseEntity<>(user, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{username}")
    public ResponseEntity<User> updateUser(@PathVariable String username, @RequestBody User user) {
        User userInDB = service.findByUserName(username);

        if (userInDB == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        userInDB.setUsername(user.getUsername());
        userInDB.setPassword(user.getPassword());
        service.saveEntry(userInDB);
        return new ResponseEntity<>(userInDB, HttpStatus.OK);
    }

}
