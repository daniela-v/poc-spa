package com.poc.api.controller;

import com.poc.api.dto.EntryDto;
import com.poc.api.mapper.EntryMapper;
import com.poc.domain.model.Entry;
import com.poc.domain.model.EntryType;
import com.poc.domain.service.EntryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/entries")
@RequiredArgsConstructor
public class EntryController {

    private final EntryService entryService;
    private final EntryMapper entryMapper;

    @GetMapping
    public ResponseEntity<List<EntryDto.EntryResponse>> getAll() {
        List<Entry> entries = entryService.getAllEntries();
        return ResponseEntity.ok(entryMapper.toResponseList(entries));
    }

    @PostMapping
    public ResponseEntity<EntryDto.EntryResponse> create(@Valid @RequestBody EntryDto.CreateEntryRequest request) {
        Entry entry = entryService.addEntry(request.numericValue(), request.selectedType(), request.freeText());
        return ResponseEntity.status(HttpStatus.CREATED).body(entryMapper.toResponse(entry));
    }

    //reference data endpoint to avoid hardcoding on the client
    @GetMapping("/types")
    public ResponseEntity<List<EntryDto.EntryTypeOption>> getTypes() {
        List<EntryDto.EntryTypeOption> types = Arrays.stream(EntryType.values())
                .map(t -> new EntryDto.EntryTypeOption(t.name()))
                .toList();
        return ResponseEntity.ok(types);
    }
}
