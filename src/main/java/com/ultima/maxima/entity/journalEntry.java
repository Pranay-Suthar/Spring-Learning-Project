package com.ultima.maxima.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "journal_entries")
//@Getter
//@Setter
@Data
public class journalEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NonNull
    private String name;
    private LocalDateTime date;

    @Column(name = "description")
    private String desc;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
