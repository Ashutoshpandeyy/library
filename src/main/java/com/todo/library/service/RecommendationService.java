package com.todo.library.service;

import com.todo.library.model.Book;
import com.todo.library.model.Category;
import com.todo.library.model.User;
import com.todo.library.repository.BookRepository;
import com.todo.library.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class RecommendationService {
    private final UserRepository userRepo;
    private final BookRepository bookRepo;

    public void addToReadingList(Long userId, Long bookId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        user.getReadingList().add(book);
        userRepo.save(user);
    }

    public void markAsRead(Long userId, Long bookId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        user.getReadBooks().add(book);
        user.getReadingList().remove(book); // optional: remove from reading list
        userRepo.save(user);
    }

    public List<Book> recommendBooks(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Simple recommendation: same category/author as read books
        Set<Book> readBooks = user.getReadBooks();
        if (readBooks.isEmpty()) return List.of();

        Set<Category> categories = readBooks.stream()
                .map(Book::getCategory)
                .collect(Collectors.toSet());

        Set<String> authors = readBooks.stream()
                .map(Book::getAuthor)
                .collect(Collectors.toSet());

        List<Book> recommended = new ArrayList<>();
        for (Category category : categories) {
            recommended.addAll(bookRepo.findByCategory(category));
        }
        for (String author : authors) {
            recommended.addAll(bookRepo.findByAuthor(author));
        }

        // remove already read
        recommended.removeAll(readBooks);

        return recommended;
    }
}

