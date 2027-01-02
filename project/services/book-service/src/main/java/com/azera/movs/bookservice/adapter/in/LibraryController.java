package com.azera.movs.bookservice.adapter.in;

import com.azera.movs.bookservice.adapter.command.CreateEntryCommand;
import com.azera.movs.bookservice.adapter.dto.CreateLibraryEntryRequest;
import com.azera.movs.bookservice.adapter.dto.LibraryEntryResponse;
import com.azera.movs.bookservice.domain.LibraryEntry;
import com.azera.movs.bookservice.application.port.in.BookManagementPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;


@Controller
@RequiredArgsConstructor
@RequestMapping("/library")
public class LibraryController {

    private final BookManagementPort service;

    @PostMapping("/create")
    public ResponseEntity<Void> createEntry(@RequestBody CreateLibraryEntryRequest request) {
        CreateEntryCommand command = new CreateEntryCommand(
                request.bookId(),
                request.userId(),
                request.readingStatus(),
                request.currentPage(),
                request.note()
        );

        LibraryEntry entry = service.createEntry(command);
        return ResponseEntity.created(URI.create("/library_entry/" + entry.getBookId())).build();
    }

    @DeleteMapping("/book/{bookId}/user/{userId}")
    public ResponseEntity<Void> deleteEntry(@PathVariable UUID userId, @PathVariable UUID bookId) {
        service.deleteEntry(bookId, userId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }


    @GetMapping("/library_entry/{bookId}/{userId}")
    public ResponseEntity<LibraryEntryResponse> getEntry(@PathVariable UUID bookId, @PathVariable UUID userId) {
        LibraryEntry entry = service.getEntry(bookId, userId);
        return ResponseEntity.status(HttpStatus.OK).body(new LibraryEntryResponse(
                entry.getBookId(),
                entry.getUserId(),
                entry.getReadingStatus(),
                entry.getCurrentPage(),
                entry.getDateAdded(),
                entry.getNote()
        ));
    }

    @GetMapping("/library_entries/{userId}")
    public ResponseEntity<List<LibraryEntryResponse>> getAllEntries(@PathVariable UUID userId) {
        List<LibraryEntryResponse> response = service.getAllEntries(userId).stream()
                                                        .map(entry -> new LibraryEntryResponse(
                                                                entry.getBookId(),
                                                                entry.getUserId(),
                                                                entry.getReadingStatus(),
                                                                entry.getCurrentPage(),
                                                                entry.getDateAdded(),
                                                                entry.getNote()
                                                        )).toList();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
