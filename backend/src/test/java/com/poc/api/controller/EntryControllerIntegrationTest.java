package com.poc.api.controller;

import com.poc.api.dto.EntryDto;
import com.poc.domain.model.Entry;
import com.poc.domain.model.EntryType;
import com.poc.domain.service.EntryService;
import com.poc.infrastructure.security.JwtTokenProvider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class EntryControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @MockBean
    private EntryService entryService;

    private Entry entry;
    private String jwtToken;

    @BeforeEach
    void setUp() {
        entry = Entry.create(42, EntryType.TYPE_A, "test text");
        jwtToken = jwtTokenProvider.generateToken("admin");
    }

    private HttpHeaders authHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(jwtToken);
        return headers;
    }

    @Test
    void testGetAllEntries() {
        when(entryService.getAllEntries()).thenReturn(List.of(entry));

        HttpEntity<Void> request = new HttpEntity<>(authHeaders());

        ResponseEntity<EntryDto.EntryResponse[]> response =
                restTemplate.exchange("/api/entries", HttpMethod.GET, request, EntryDto.EntryResponse[].class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().length).isEqualTo(1);
        assertThat(response.getBody()[0].freeText()).isEqualTo("test text");

        verify(entryService, times(1)).getAllEntries();
    }

    @Test
    void testCreateEntry() {
        EntryDto.CreateEntryRequest requestDto = new EntryDto.CreateEntryRequest(42, EntryType.TYPE_A, "test text");

        when(entryService.addEntry(requestDto.numericValue(), requestDto.selectedType(), requestDto.freeText()))
                .thenReturn(Entry.create(requestDto.numericValue(), requestDto.selectedType(), requestDto.freeText()));

        HttpEntity<EntryDto.CreateEntryRequest> request = new HttpEntity<>(requestDto, authHeaders());

        ResponseEntity<EntryDto.EntryResponse> response =
                restTemplate.exchange("/api/entries", HttpMethod.POST, request, EntryDto.EntryResponse.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().freeText()).isEqualTo("test text");

        verify(entryService, times(1)).addEntry(requestDto.numericValue(), requestDto.selectedType(), requestDto.freeText());
    }

    @Test
    void testGetTypes() {
        HttpEntity<Void> request = new HttpEntity<>(authHeaders());

        ResponseEntity<EntryDto.EntryTypeOption[]> response =
                restTemplate.exchange("/api/entries/types", HttpMethod.GET, request, EntryDto.EntryTypeOption[].class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().length).isEqualTo(EntryType.values().length);
        assertThat(response.getBody()[0].value()).isEqualTo(EntryType.values()[0].name());
    }
}
