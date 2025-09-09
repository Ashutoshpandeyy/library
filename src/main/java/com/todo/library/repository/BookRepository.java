package com.todo.library.repository;

import com.todo.library.model.Book;
import com.todo.library.model.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByIsbn(String isbn);
    Page<Book> findByAuthorIgnoreCase(String author, Pageable pageable);
    Page<Book> findByCategory(Category category, Pageable pageable);
    List<Book> findByCategory(Category category);
    List<Book> findByAuthor(String author);
}
