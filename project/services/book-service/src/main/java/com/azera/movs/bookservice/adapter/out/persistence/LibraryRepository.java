package com.azera.movs.bookservice.adapter.out.persistence;

import com.azera.movs.bookservice.adapter.out.LibraryEntryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibraryRepository extends JpaRepository<LibraryEntryEntity, LibraryEntryId> {

}
