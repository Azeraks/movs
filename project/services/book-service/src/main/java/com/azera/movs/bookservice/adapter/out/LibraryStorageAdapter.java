package com.azera.movs.bookservice.adapter.out;

import com.azera.movs.bookservice.adapter.out.mapper.LibraryMapper;
import com.azera.movs.bookservice.adapter.out.persistence.LibraryEntryId;
import com.azera.movs.bookservice.adapter.out.persistence.LibraryRepository;
import com.azera.movs.bookservice.domain.LibraryEntry;
import com.azera.movs.bookservice.application.port.out.LibraryStoragePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class LibraryStorageAdapter implements LibraryStoragePort {

    private final LibraryRepository repository;

    @Override
    public LibraryEntry save(LibraryEntry entry) {
        repository.save(LibraryMapper.toEntity(entry));
        return entry;
    }

    @Override
    public boolean existsById(UUID bookId, UUID userId) {
        LibraryEntryId entryId = new LibraryEntryId(bookId, userId);
        return repository.existsById(entryId);
    }

    @Override
    public void deleteEntry(UUID bookId, UUID userId) {
        LibraryEntryId entryId = new LibraryEntryId(bookId, userId);
        repository.deleteById(entryId);
    }

    @Override
    public LibraryEntry getEntry(UUID bookId, UUID userId) {
        LibraryEntryId entryId = new LibraryEntryId(bookId, userId);
        return LibraryMapper.toDomain(repository.getById(entryId));
    }

    @Override
    public List<LibraryEntry> findAll(UUID userId) {
        return repository.findAllByUserId(userId).stream()
                .map(e -> LibraryMapper.toDomain(e))
                .toList();
    }
}
