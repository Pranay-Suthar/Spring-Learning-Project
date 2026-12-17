package com.ultima.maxima.repository;

import com.ultima.maxima.entity.User;
import com.ultima.maxima.entity.journalEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface userRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);

}
