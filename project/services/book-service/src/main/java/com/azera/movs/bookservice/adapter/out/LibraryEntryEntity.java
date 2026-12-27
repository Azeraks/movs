package com.azera.movs.bookservice.adapter.out;

import com.azera.movs.bookservice.adapter.out.persistence.LibraryEntryId;
import com.azera.movs.bookservice.domain.ReadingStatus;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.Instant;


@Entity
@Getter
@Table(name = "library_entry")
public class LibraryEntryEntity {

    @EmbeddedId
    private LibraryEntryId id;

    @Column(name = "reading_status")
    private ReadingStatus readingStatus;

    @Column(name = "current_page")
    private Integer currentPage;

    @GeneratedValue
    @Column(name = "date_added")
    private Instant dateAdded;

    @Column(name = "note")
    private String note;


    protected LibraryEntryEntity() {

    }

    public LibraryEntryEntity(LibraryEntryId id, ReadingStatus rs, Integer cp, Instant date, String n) {
        this.id = id;
        this.readingStatus = rs;
        this.currentPage = cp;
        this.dateAdded = date;
        this.note = n;
    }
}
