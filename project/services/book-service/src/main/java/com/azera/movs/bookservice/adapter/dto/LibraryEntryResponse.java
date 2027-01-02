package com.azera.movs.bookservice.adapter.dto;

import com.azera.movs.bookservice.domain.ReadingStatus;

import java.time.Instant;
import java.util.UUID;

public record LibraryEntryResponse(
        UUID bookId,
        UUID userId,
        ReadingStatus readingStatus,
        Integer currentPage,
        Instant dateAdded,
        String note
){}
