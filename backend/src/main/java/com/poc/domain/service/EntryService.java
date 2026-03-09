package com.poc.domain.service;

import com.poc.domain.model.Entry;
import com.poc.domain.model.EntryType;
import com.poc.domain.repository.EntryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EntryService {

    private final EntryRepository entryRepository;

    @Transactional
    public Entry addEntry(Integer numericValue, EntryType selectedType, String freeText) {
        Entry entry = Entry.create(numericValue, selectedType, freeText);
        return entryRepository.save(entry);
    }

    @Transactional(readOnly = true)
    public List<Entry> getAllEntries() {
        return entryRepository.findAll();
    }
}
