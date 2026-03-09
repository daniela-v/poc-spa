package com.poc.domain.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "entries")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA needs no-arg; protected keeps encapsulation
@ToString
public class Entry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numeric_value", nullable = false)
    private Integer numericValue;

    @Enumerated(EnumType.STRING)
    @Column(name = "selected_type", nullable = false)
    private EntryType selectedType;

    @Column(name = "free_text", nullable = false, length = 255)
    private String freeText;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    //Enforcing invariants at construction time.
    public static Entry create(Integer numericValue, EntryType selectedType, String freeText) {
        if (numericValue == null) {
            throw new IllegalArgumentException("Numeric value must not be null");
        }
        if (selectedType == null) {
            throw new IllegalArgumentException("Entry type must not be null");
        }
        if (freeText == null) {
            throw new IllegalArgumentException("Free text must not be null");
        }
        if (freeText.length() > 255) {
            throw new IllegalArgumentException("Free text must not exceed 255 characters");
        }

        Entry entry = new Entry();
        entry.numericValue = numericValue;
        entry.selectedType = selectedType;
        entry.freeText = freeText.trim();
        entry.createdAt = Instant.now();
        return entry;
    }
}
