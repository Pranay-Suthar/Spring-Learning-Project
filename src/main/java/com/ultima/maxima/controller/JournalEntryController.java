package com.ultima.maxima.controller;

import com.ultima.maxima.entity.JournalEntry;
import com.ultima.maxima.entity.User;
import com.ultima.maxima.service.JournalEntryService;
import com.ultima.maxima.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journal")
@Tag(name = "1. Journal Entries", description = "Public APIs to Read, Create, Update and Delete Journal Entry")
public class JournalEntryController {

    private final JournalEntryService journalService;
    private final UserService userService;
    
    public JournalEntryController(JournalEntryService journalService, UserService userService) {
        this.journalService = journalService;
        this.userService = userService;
    }

    @PreAuthorize("#username == authentication.name")
    @GetMapping("/{username}")
    @Operation(summary = "Get all entries of user")
    public ResponseEntity<List<JournalEntry>> getAllJournalEntriesOfUser(@PathVariable String username) {
        User user = userService.findByUsername(username);
        List<JournalEntry> list = user.getEntries();
        if (list == null)
            list = new ArrayList<>();
        if (list.isEmpty()){
            return new ResponseEntity<>(list, HttpStatus.OK);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @PreAuthorize("#username == authentication.name")
    @PostMapping("{username}")
    @Operation(summary = "Create entries")
    public ResponseEntity<String> createEntry(@PathVariable String username, @RequestBody JournalEntry entry) {

        User user = userService.findByUsername(username);

        if (user == null)
            return new ResponseEntity<>("User Not Found", HttpStatus.NOT_FOUND);
        else {
            entry.setDate(LocalDateTime.now());
            entry.setUser(user);

            if (user.getEntries() == null) {
                user.setEntries(new ArrayList<>());
            }

            user.getEntries().add(entry);
            userService.saveUser(user);

            return new ResponseEntity<>("Entry Created", HttpStatus.CREATED);
        }

    }

    @PreAuthorize("#username == authentication.name")
    @PutMapping("/{username}/{id}")
    @Operation(summary = "Update entries")
    public ResponseEntity<String> updateJournalEntry(@PathVariable String username, @PathVariable Long id, @RequestBody JournalEntry newEntry){
        JournalEntry oldEntry = journalService.findById(id).orElse(null);

        if (oldEntry == null)
            return new ResponseEntity<>("Entry Not Found", HttpStatus.NOT_FOUND);
        else if (!oldEntry.getUser().getUsername().equals(username)) {
            return new ResponseEntity<>("You can only update your own entries", HttpStatus.FORBIDDEN);
        } else {
            oldEntry.setName(newEntry.getName() != null && !newEntry.getName().isEmpty() ? newEntry.getName() : oldEntry.getName());
            oldEntry.setDesc(newEntry.getDesc() != null && !newEntry.getDesc().isEmpty() ? newEntry.getDesc() : oldEntry.getDesc());
            journalService.saveEntry(oldEntry);
        }

        return new ResponseEntity<>("Updated Successfully", HttpStatus.OK);

    }

    @PreAuthorize("#username == authentication.name")
    @DeleteMapping("/{username}/{id}")
    @Operation(summary = "Delete entries")
    public ResponseEntity<String> deleteJournalEntry(@PathVariable Long id, @PathVariable String username) {

        JournalEntry entry = journalService.findById(id).orElse(null);

        if (entry == null) {
            return new ResponseEntity<>("Entry Not Found", HttpStatus.NOT_FOUND);
        } else if (!entry.getUser().getUsername().equals(username)){
            return new ResponseEntity<>("You can only delete your own entries", HttpStatus.FORBIDDEN);
        } else {
            journalService.deleteById(id);
            return new ResponseEntity<>("Entry Deleted Successfully!!!!", HttpStatus.OK);
        }

    }

}
