package com.azera.movs.bookservice.application.port.out;

import com.azera.movs.bookservice.domain.LibraryEntry;

import java.util.List;
import java.util.UUID;

public interface LibraryStoragePort {

    LibraryEntry save(LibraryEntry entry);
    boolean existsById(UUID bookId, UUID userId);
    void deleteEntry(UUID bookId, UUID userId);
    LibraryEntry getEntry(UUID bookId, UUID userId);
    List<LibraryEntry> findAll(UUID userId);
}
