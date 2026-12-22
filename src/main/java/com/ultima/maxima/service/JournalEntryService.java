package com.ultima.maxima.service;
import com.ultima.maxima.entity.JournalEntry;
import com.ultima.maxima.repository.JournalEntryRepository;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

@Service
public class JournalEntryService {


    private final JournalEntryRepository repository;

    public JournalEntryService(JournalEntryRepository repository){
        this.repository = repository;
    }

    public JournalEntry saveEntry(JournalEntry entry){
        return repository.save(entry);
    }

    public List<JournalEntry> getAll() {
        return repository.findAll();
    }

    public Optional<JournalEntry> findById(Long id){
        return repository.findById(id);
    }

    public void deleteById(Long id){
        repository.deleteById(id);
    }


}
