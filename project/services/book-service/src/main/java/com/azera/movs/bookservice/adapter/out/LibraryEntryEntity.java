package com.azera.movs.bookservice.adapter.out;

import com.azera.movs.bookservice.adapter.out.persistence.LibraryEntryId;
import com.azera.movs.bookservice.domain.ReadingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;


@Entity
@Getter
@Table(name = "library_entry")
public class LibraryEntryEntity {

    @EmbeddedId
    private LibraryEntryId id;

    @Enumerated(EnumType.STRING)
    @Column(name = "reading_status")
    private ReadingStatus readingStatus;

    @Column(name = "current_page")
    private Integer currentPage;

    @CreationTimestamp
    @Column(name = "date_added", nullable = false, updatable = false)
    private Instant dateAdded;

    @Column(name = "note")
    private String note;


    protected LibraryEntryEntity() {}

    public LibraryEntryEntity(LibraryEntryId id, ReadingStatus rs, Integer cp, Instant date, String n) {
        this.id = id;
        this.readingStatus = rs;
        this.currentPage = cp;
        this.dateAdded = date;
        this.note = n;
    }
}
