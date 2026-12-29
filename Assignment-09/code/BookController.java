package com.example.loggingmonitoring.controller;

import com.example.loggingmonitoring.service.BookService;
import jakarta.validation.constraints.Positive;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
public class BookController {

    private static final Logger log =
            LoggerFactory.getLogger(BookController.class);

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<String> getBook(
            @PathVariable @Positive(message = "Book id must be positive") Long id) {

        log.info("Received request to retrieve a book");
        String book = bookService.findBookById(id);
        return ResponseEntity.ok(book);
    }
}
