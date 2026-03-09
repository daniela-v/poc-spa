package com.poc.domain.repository;

import com.poc.domain.model.Entry;

import java.util.List;

public interface EntryRepository {
    Entry save(Entry entry);
    List<Entry> findAll();
}
