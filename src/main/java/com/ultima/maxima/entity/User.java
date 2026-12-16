package com.ultima.maxima.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NonNull;
import org.springframework.stereotype.Indexed;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
//@Getter
//@Setter
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_name" , unique = true)
    @NonNull
    private String userName;

    @NonNull
    private String password;

    @ManyToOne
    private List<journalEntry> entries = new ArrayList<>();

}
