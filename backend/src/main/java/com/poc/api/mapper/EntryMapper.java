package com.poc.api.mapper;

import com.poc.api.dto.EntryDto;
import com.poc.domain.model.Entry;
import org.springframework.stereotype.Component;

import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class EntryMapper {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_INSTANT.withZone(ZoneOffset.UTC);

    public EntryDto.EntryResponse toResponse(Entry entry) {
        return new EntryDto.EntryResponse(
                entry.getId(),
                entry.getNumericValue(),
                entry.getSelectedType(),
                entry.getFreeText(),
                FORMATTER.format(entry.getCreatedAt())
        );
    }

    public List<EntryDto.EntryResponse> toResponseList(List<Entry> entries) {
        return entries.stream().map(this::toResponse).toList();
    }
}
