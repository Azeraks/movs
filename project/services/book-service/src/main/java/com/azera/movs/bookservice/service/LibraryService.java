package com.azera.movs.bookservice.service;

import com.azera.movs.bookservice.adapter.command.CreateEntryCommand;
import com.azera.movs.bookservice.adapter.dto.CreateLibraryEntryRequest;
import com.azera.movs.bookservice.domain.LibraryEntry;
import com.azera.movs.bookservice.domain.ReadingStatus;
import com.azera.movs.bookservice.port.in.BookManagementPort;
import com.azera.movs.bookservice.port.out.LibraryStoragePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LibraryService implements BookManagementPort {

    private final LibraryStoragePort storage;


    @Override
    public LibraryEntry createEntry(CreateEntryCommand command) {
        int page = command.currentPage() != null ? command.currentPage() : 0;
        LibraryEntry entry = new LibraryEntry.Builder()
                .bookUserIds(command.bookId(), command.userId())
                .readingStatus(command.readingStatus())
                .currentPage(page)
                .note(command.note())
                .build();

        storage.save(entry);
    }

    @Override
    public LibraryEntry searchEntry(UUID bookId, UUID userId) {
        return null;
    }

    @Override
    public void deleteEntry(UUID bookId, UUID userId) {

    }

    @Override
    public LibraryEntry updateEntry() {
        return null;
    }

    @Override
    public LibraryEntry getEntry(UUID bookId, UUID userId) {
        return null;
    }

    @Override
    public List<LibraryEntry> getAllEntries() {
        return List.of();
    }
}
