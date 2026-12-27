package com.azera.movs.bookservice.adapter.dto;


import com.azera.movs.bookservice.domain.ReadingStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.UUID;

public record CreateLibraryEntryRequest(
        @NotNull UUID bookId,
        @NotNull UUID userId,
        ReadingStatus readingStatus,
        @PositiveOrZero Integer currentPage,
        String note
) {}
