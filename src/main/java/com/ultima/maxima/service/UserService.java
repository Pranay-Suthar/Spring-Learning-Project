package com.ultima.maxima.service;
import com.ultima.maxima.entity.User;
import com.ultima.maxima.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;


@Service
@Slf4j
public class UserService {

    private final UserRepository repository;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository repository){
        this.repository = repository;
    }

    public boolean saveUser(User user) {

        if (user.getUsername() == null || user.getUsername().isBlank()){
            log.error("Username is Blank");
            return false;
        }

        if (user.getPassword() != null && !user.getPassword().startsWith("$2a$") && !user.getPassword().startsWith("$2b$")) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("User"));
            repository.save(user);
            return true;
        } else {
            log.error("USER details are incomplete , Try Again");
            return false;
        }
    }

    public boolean saveUserAsAdmin(User user) {

        if (user.getUsername() == null || user.getUsername().isBlank()){
            log.error("Username is Blank");
            return false;
        }

        if (user.getPassword() != null && !user.getPassword().startsWith("$2a$") && !user.getPassword().startsWith("$2b$")) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("ADMIN"));
            repository.save(user);
            return true;
        } else {
            log.error("ADMIN details are incomplete , Try Again");
            return false;
        }
    }

    public boolean verifyPassword(String username, String oldPassword){
        User userInDB = repository.findByUsername(username);

        if (userInDB == null) return false;

        return passwordEncoder.matches(oldPassword, userInDB.getPassword());

    }


    public List<User> getAll() {
        return repository.findAll();
    }

    public Optional<User> findById(Long id){
        return repository.findById(id);
    }

    public void deleteById(Long id){
        repository.deleteById(id);
    }

    public User findByUsername(String username){
        return repository.findByUsername(username);
    }

}
