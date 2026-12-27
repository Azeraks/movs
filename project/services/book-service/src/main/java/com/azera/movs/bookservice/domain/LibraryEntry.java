package com.azera.movs.bookservice.domain;

import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
public class LibraryEntry {

    private final UUID bookId;
    private final UUID userId;
    private ReadingStatus readingStatus;
    private Integer currentPage;
    private Instant dateAdded;
    private String note;


    LibraryEntry(Builder builder) {
        this.bookId = builder.bookId;
        this.userId = builder.userId;
        this.readingStatus = builder.readingStatus;
        this.currentPage = builder.currentPage;
        this.dateAdded = builder.dateAdded;
        this.note = builder.note;
    }

    public static class Builder {

        private UUID bookId;
        private UUID userId;
        private ReadingStatus readingStatus;
        private Integer currentPage;
        private Instant dateAdded;
        private String note;

        public Builder bookUserIds(UUID bookId, UUID userId) {
            this.bookId = bookId;
            this.userId = userId;
            return this;
        }

        public Builder readingStatus(ReadingStatus readingStatus) {
            this.readingStatus = readingStatus;
            return this;
        }

        public Builder currentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }

        public Builder dateAdded(Instant date) {
            this.dateAdded = date;
            return this;
        }

        public Builder note(String note) {
            this.note = note;
            return this;
        }

        public LibraryEntry build() {
            return new LibraryEntry(this);
        }

    }
}
