package com.ultima.maxima.service;
import com.ultima.maxima.entity.User;
import com.ultima.maxima.entity.journalEntry;
import com.ultima.maxima.repository.journalEntryRepository;
import com.ultima.maxima.repository.userRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class userService {

    private final userRepository repository;

    public userService(userRepository repository){
        this.repository = repository;
    }

    public User saveEntry(User user){
        return repository.save(user);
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

    public User findByUserName(String username){
        return repository.findByUsername(username);
    }

}
