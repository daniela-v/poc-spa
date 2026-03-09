package com.poc.api.dto;

import com.poc.domain.model.EntryType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTOs are api contracts, decoupling the api surface from the domain model.
 */
public class EntryDto {

    public record CreateEntryRequest(
            @NotNull(message = "Numeric value is required")
            Integer numericValue,

            @NotNull(message = "Type selection is required")
            EntryType selectedType,

            @NotBlank(message = "Free text is required")
            @Size(max = 255, message = "Free text must not exceed 255 characters")
            String freeText
    ) {}

    public record EntryResponse(
            Long id,
            Integer numericValue,
            EntryType selectedType,
            String freeText,
            String createdAt
    ) {}

    //Simple login request and responses - only for the purpose of the small app to implement security
    public record TokenResponse(String token, String type) {
        public TokenResponse(String token) {
            this(token, "Bearer");
        }
    }

    public record LoginRequest(
            @NotBlank String username,
            @NotBlank String password
    ) {}

    public record EntryTypeOption(String value) {}
}
