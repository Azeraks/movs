package com.azera.movs.bookservice.application.service.exception;

public class LibraryEntryNotFoundException extends RuntimeException {
    public LibraryEntryNotFoundException(String message) { super(message); }
}
