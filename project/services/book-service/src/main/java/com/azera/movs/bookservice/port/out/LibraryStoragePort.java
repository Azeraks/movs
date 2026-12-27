package com.azera.movs.bookservice.port.out;

import com.azera.movs.bookservice.domain.LibraryEntry;

public interface LibraryStoragePort {

    LibraryEntry save(LibraryEntry entry);
}
