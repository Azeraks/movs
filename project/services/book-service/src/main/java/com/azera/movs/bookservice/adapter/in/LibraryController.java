package com.azera.movs.bookservice.adapter.in;

import com.azera.movs.bookservice.adapter.command.CreateEntryCommand;
import com.azera.movs.bookservice.adapter.dto.CreateLibraryEntryRequest;
import com.azera.movs.bookservice.domain.LibraryEntry;
import com.azera.movs.bookservice.port.in.BookManagementPort;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.net.URI;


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

        return ResponseEntity.created(URI.create(
                "New Entry created \nBook: " +
                entry.getBookId() +
                "\nUser: " +
                entry.getUserId())).build();
    }

}
