ALTER TABLE library_entry
    ALTER COLUMN reading_status SET DEFAULT NULL;

ALTER TABLE library_entry
    ALTER COLUMN current_page SET DEFAULT 0;