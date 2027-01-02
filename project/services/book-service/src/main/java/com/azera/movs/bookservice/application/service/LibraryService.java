package com.azera.movs.bookservice.application.service;

import com.azera.movs.bookservice.adapter.command.CreateEntryCommand;
import com.azera.movs.bookservice.domain.LibraryEntry;
import com.azera.movs.bookservice.application.port.in.BookManagementPort;
import com.azera.movs.bookservice.application.port.out.LibraryStoragePort;
import com.azera.movs.bookservice.application.service.exception.LibraryEntryNotFoundException;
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
        return storage.save(entry);
    }


    @Override
    public void deleteEntry(UUID bookId, UUID userId) {
        if (!storage.existsById(bookId, userId)) {
            throw new LibraryEntryNotFoundException("Library entry with userId: " +
                userId +
                "and bookId: " +
                bookId +
                " does not exist.");
        }
        storage.deleteEntry(bookId, userId);
    }

    @Override
    public LibraryEntry updateEntry() {
        return null;
    }

    @Override
    public LibraryEntry getEntry(UUID bookId, UUID userId) {
        if(!storage.existsById(bookId, userId)) {
            throw new LibraryEntryNotFoundException("Library entry with userId: " +
                    userId +
                    "and bookId: " +
                    bookId +
                    " does not exist.");
        }
        return storage.getEntry(bookId, userId);
    }

    @Override
    public List<LibraryEntry> getAllEntries(UUID userId) {
        return storage.findAll(userId);
    }
}
