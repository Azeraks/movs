CREATE TABLE library_entry (
       book_id UUID NOT NULL,
       user_id UUID NOT NULL,
       reading_status VARCHAR(30) DEFAULT 'WANT_TO_READ',
       current_page INT,
       date_added TIMESTAMP NOT NULL DEFAULT current_timestamp,
       note VARCHAR(255),

       PRIMARY KEY(book_id, user_id),
       CONSTRAINT check_readingStatus
           CHECK (reading_status in ('WANT_TO_READ', 'READING', 'FINISHED', 'ABANDONED')),
       CONSTRAINT currentPage
           CHECK (current_page >= 0)
)