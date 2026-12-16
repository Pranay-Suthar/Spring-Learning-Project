package com.ultima.maxima.controller;

import com.ultima.maxima.entity.journalEntry;
import com.ultima.maxima.service.journalEntryService;
import jakarta.persistence.PostUpdate;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journal")
public class journalEntryController {

    private final journalEntryService service;

    public journalEntryController(journalEntryService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<journalEntry>> getAll() {
        List<journalEntry> list = service.getAll();
        if (list != null && !list.isEmpty()){
            return new ResponseEntity<>(list, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<journalEntry> createEntry(@RequestBody journalEntry entry) {
        try {
            entry.setDate(LocalDateTime.now());
            service.saveEntry(entry);
            return new ResponseEntity<>(entry, HttpStatus.CREATED);
        } catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }

    @GetMapping("/id/{id}")
    public ResponseEntity<journalEntry> getJournalEntryById(@PathVariable Long id){
        Optional<journalEntry> journalEntry = service.findById(id);
        if (journalEntry.isPresent()){
            return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity<?> deleteJournalEntry(@PathVariable Long id){
        if (service.findById(id).isPresent()){
            service.deleteById(id);
            return new ResponseEntity<>(HttpStatus.ACCEPTED);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    @PutMapping("/id/{id}")
    public ResponseEntity<journalEntry> updateJournalEntry(@PathVariable Long id, @RequestBody journalEntry newEntry){
        journalEntry oldEntry = service.findById(id).orElse(null);

        if (oldEntry == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            oldEntry.setName(newEntry.getName() != null && !newEntry.getName().isEmpty() ? newEntry.getName() : oldEntry.getName());
            oldEntry.setDesc(newEntry.getDesc() != null && !newEntry.getDesc().isEmpty() ? newEntry.getDesc() : oldEntry.getDesc());
            service.saveEntry(oldEntry);
        }

        return new ResponseEntity<>(oldEntry, HttpStatus.ACCEPTED);

    }

}
