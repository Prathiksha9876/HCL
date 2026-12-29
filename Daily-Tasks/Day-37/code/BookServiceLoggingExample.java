package com.example.booksapi.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class BookServiceLoggingExample {

    private static final Logger log =
            LoggerFactory.getLogger(BookServiceLoggingExample.class);

    public void logBookOperations() {
        log.info("Fetching all books");
        log.info("Creating a new book");
        log.warn("Book not found");
        log.error("Failed to process book request");
    }
}
