package com.azera.movs.bookservice.adapter.dto;

import com.azera.movs.bookservice.domain.ReadingStatus;

public record UpdateLibraryEntryRequest(
        ReadingStatus readingStatus,
        int currentPage,
        String note
) {}
