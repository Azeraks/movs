package com.azera.movs.bookservice.adapter.out;

import com.azera.movs.bookservice.adapter.out.mapper.LibraryMapper;
import com.azera.movs.bookservice.adapter.out.persistence.LibraryRepository;
import com.azera.movs.bookservice.domain.LibraryEntry;
import com.azera.movs.bookservice.port.out.LibraryStoragePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LibraryStorageAdapter implements LibraryStoragePort {

    private final LibraryRepository repository;

    @Override
    public LibraryEntry save(LibraryEntry entry) {
        repository.save(LibraryMapper.toEntity(entry));
        return entry;
    }
}
