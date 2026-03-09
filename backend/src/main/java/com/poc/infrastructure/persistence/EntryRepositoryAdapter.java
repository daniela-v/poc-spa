package com.poc.infrastructure.persistence;

import com.poc.domain.model.Entry;
import com.poc.domain.repository.EntryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Infrastructure adapter = bridges the domain interface with Spring Data JPA.
 * The domain service has no idea this exists — it only knows EntryRepository.
 */
@Repository
@RequiredArgsConstructor
public class EntryRepositoryAdapter implements EntryRepository {

    private final JpaEntryRepository jpaEntryRepository;

    @Override
    public Entry save(Entry entry) {
        return jpaEntryRepository.save(entry);
    }

    @Override
    public List<Entry> findAll() {
        return jpaEntryRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }
}
