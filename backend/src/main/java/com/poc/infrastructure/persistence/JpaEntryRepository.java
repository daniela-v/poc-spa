package com.poc.infrastructure.persistence;

import com.poc.domain.model.Entry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaEntryRepository extends JpaRepository<Entry, Long> {
}
