package com.azera.movs.bookservice.adapter.command;

import com.azera.movs.bookservice.domain.ReadingStatus;
import java.util.UUID;

public record CreateEntryCommand(
        UUID bookId,
        UUID userId,
        ReadingStatus readingStatus,
        Integer currentPage,
        String note
) {}
