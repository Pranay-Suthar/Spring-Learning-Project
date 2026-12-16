package com.ultima.maxima.service;
import com.ultima.maxima.entity.journalEntry;
import com.ultima.maxima.repository.journalEntryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class journalEntryService {

    private final journalEntryRepository repository;

    public journalEntryService(journalEntryRepository repository){
        this.repository = repository;
    }

    public journalEntry saveEntry(journalEntry entry){
        return repository.save(entry);
    }

    public List<journalEntry> getAll() {
        return repository.findAll();
    }

    public Optional<journalEntry> findById(Long id){
        return repository.findById(id);
    }

    public void deleteById(Long id){
        repository.deleteById(id);
    }



}
