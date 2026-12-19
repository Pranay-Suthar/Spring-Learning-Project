package com.ultima.maxima.controller;

import com.ultima.maxima.entity.JournalEntry;
import com.ultima.maxima.entity.User;
import com.ultima.maxima.service.JournalEntryService;
import com.ultima.maxima.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private final JournalEntryService journalService;
    private final UserService userService;
    
    public JournalEntryController(JournalEntryService journalService, UserService userService) {
        this.journalService = journalService;
        this.userService = userService;
    }

    @GetMapping("{username}")
    public ResponseEntity<List<JournalEntry>> getAllJournalEntriesOfUser(@PathVariable String username) {
        User user = userService.findByUsername(username);
        List<JournalEntry> list = user.getEntries();
        if (list != null && !list.isEmpty()){
            return new ResponseEntity<>(list, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("{username}")
    public ResponseEntity<JournalEntry> createEntry(@PathVariable String username, @RequestBody JournalEntry entry) {
        try {
            User user = userService.findByUsername(username);

            entry.setDate(LocalDateTime.now());
            entry.setUser(user);
            List<JournalEntry> entries = user.getEntries();
            entries.add(entry);

            userService.saveUser(user);

            return new ResponseEntity<>(entry, HttpStatus.CREATED);
        } catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }

    @GetMapping("/id/{id}")
    public ResponseEntity<JournalEntry> getJournalEntryById(@PathVariable Long id){
        Optional<JournalEntry> journalEntry = journalService.findById(id);
        if (journalEntry.isPresent()){
            return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity<?> deleteJournalEntry(@PathVariable Long id) {

        if (journalService.findById(id).isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        journalService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @PutMapping("/id/{username}/{id}")
    public ResponseEntity<JournalEntry> updateJournalEntry(@PathVariable Long id, @RequestBody JournalEntry newEntry, @PathVariable String username){
        JournalEntry oldEntry = journalService.findById(id).orElse(null);

        if (oldEntry == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            oldEntry.setName(newEntry.getName() != null && !newEntry.getName().isEmpty() ? newEntry.getName() : oldEntry.getName());
            oldEntry.setDesc(newEntry.getDesc() != null && !newEntry.getDesc().isEmpty() ? newEntry.getDesc() : oldEntry.getDesc());
            journalService.saveEntry(oldEntry);
        }

        return new ResponseEntity<>(oldEntry, HttpStatus.ACCEPTED);

    }

}
