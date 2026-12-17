package com.hcl.books.service;

import com.hcl.books.model.Book;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    private final ConcurrentMap<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public Book create(Book request) {
        long id = nextId.getAndIncrement();
        Book saved = new Book(id, request.getTitle(), request.getAuthor(),
                request.getCategory(), request.getPublishedYear());
        books.put(id, saved);
        return saved;
    }

    public List<Book> findAll() {
        return books.values().stream()
                .sorted(Comparator.comparing(Book::getId))
                .toList();
    }

    public Book findById(Long id) {
        return books.get(id);
    }

    public Book update(Long id, Book request) {
        if (!books.containsKey(id)) return null;
        Book updated = new Book(id, request.getTitle(), request.getAuthor(),
                request.getCategory(), request.getPublishedYear());
        books.put(id, updated);
        return updated;
    }

    public boolean delete(Long id) {
        return books.remove(id) != null;
    }

    public List<Book> search(String title, String author, String category) {
        return books.values().stream()
                .filter(book -> matches(book.getTitle(), title))
                .filter(book -> matches(book.getAuthor(), author))
                .filter(book -> matches(book.getCategory(), category))
                .sorted(Comparator.comparing(Book::getId))
                .toList();
    }

    private boolean matches(String value, String query) {
        return query == null || query.isBlank()
                || (value != null && value.toLowerCase(Locale.ROOT)
                .contains(query.trim().toLowerCase(Locale.ROOT)));
    }
}
