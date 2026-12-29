package com.azera.movs.bookservice.adapter.out.mapper;

import com.azera.movs.bookservice.adapter.out.LibraryEntryEntity;
import com.azera.movs.bookservice.adapter.out.persistence.LibraryEntryId;
import com.azera.movs.bookservice.domain.LibraryEntry;
import org.springframework.stereotype.Component;

@Component
public class LibraryMapper {

    public static LibraryEntry toDomain(LibraryEntryEntity entity) {
        return new LibraryEntry.Builder()
                .bookUserIds(entity.getId().bookId(), entity.getId().userId())
                .readingStatus(entity.getReadingStatus())
                .currentPage(entity.getCurrentPage())
                .dateAdded(entity.getDateAdded())
                .note(entity.getNote())
                .build();
    }


    public static LibraryEntryEntity toEntity(LibraryEntry entry) {
        return new LibraryEntryEntity(
                new LibraryEntryId(entry.getBookId(), entry.getUserId()),
                entry.getReadingStatus(),
                entry.getCurrentPage(),
                entry.getDateAdded(),
                entry.getNote()
        );
    }
}
