package com.example.loggingmonitoring.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private static final Logger log =
            LoggerFactory.getLogger(BookService.class);

    public String findBookById(Long id) {
        log.info("Searching for book with id={}", id);

        try {
            if (id == null || id <= 0) {
                throw new IllegalArgumentException("Book id must be positive");
            }

            // Demonstrates service failure handling.
            if (id == 999L) {
                throw new IllegalStateException("Book service is temporarily unavailable");
            }

            return "Book-" + id;

        } catch (IllegalArgumentException exception) {
            log.warn("Book lookup validation failed: {}", exception.getMessage());
            throw exception;

        } catch (Exception exception) {
            log.error("Book lookup failed for id={}", id, exception);
            throw exception;
        }
    }
}
