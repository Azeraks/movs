package com.azera.movs.bookservice.adapter.out.persistence;

import com.azera.movs.bookservice.domain.LibraryEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryRepository extends JpaRepository<LibraryEntry, LibraryEntryId> {

}
