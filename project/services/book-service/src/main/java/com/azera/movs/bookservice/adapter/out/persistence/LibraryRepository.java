package com.azera.movs.bookservice.adapter.out.persistence;

import com.azera.movs.bookservice.adapter.out.LibraryEntryEntity;
import com.azera.movs.bookservice.domain.LibraryEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface LibraryRepository extends JpaRepository<LibraryEntryEntity, LibraryEntryId> {

    boolean existsById(LibraryEntryId id);
    void deleteById(LibraryEntryId id);
    LibraryEntryEntity getById(LibraryEntryId id);


    @Query("""
        SELECT e FROM LibraryEntryEntity e
            where e.id.userId = :userId
    """)
    List<LibraryEntryEntity> findAllByUserId(@Param("userId") UUID userId);
}
