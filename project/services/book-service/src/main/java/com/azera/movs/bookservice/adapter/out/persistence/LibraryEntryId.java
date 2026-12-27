package com.azera.movs.bookservice.adapter.out.persistence;

import jakarta.persistence.Embeddable;

import java.util.UUID;

@Embeddable
public record LibraryEntryId(
        UUID bookId,
        UUID userId)
{}
