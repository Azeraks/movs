package com.azera.movs.bookservice.port.in;

import com.azera.movs.bookservice.adapter.command.CreateEntryCommand;
import com.azera.movs.bookservice.domain.LibraryEntry;
import com.azera.movs.bookservice.domain.ReadingStatus;

import java.util.List;
import java.util.UUID;

public interface BookManagementPort {

    LibraryEntry createEntry(CreateEntryCommand command);
    LibraryEntry searchEntry(UUID bookId, UUID userId);
    void deleteEntry(UUID bookId, UUID userId);

    LibraryEntry updateEntry();

    LibraryEntry getEntry(UUID bookId, UUID userId);
    List<LibraryEntry> getAllEntries();
}
