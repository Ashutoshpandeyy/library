package com.todo.library.service;

import com.todo.library.dto.BookRequest;
import com.todo.library.mapper.BookMapper;
import com.todo.library.model.Book;
import com.todo.library.model.Category;
import com.todo.library.repository.BookRepository;
import jakarta.persistence.EntityNotFoundException;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service

public class BookService {
    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public Book create(BookRequest req) {
        repo.findByIsbn(req.isbn()).ifPresent(b -> {
            throw new DataIntegrityViolationException("ISBN already exists: " + req.isbn());
        });
        Book entity = BookMapper.toEntity(req);
        return repo.save(entity);
    }


    @Transactional(readOnly = true)
    public Page<Book> listAll(Pageable pageable) {
        return repo.findAll(pageable);
    }
    @Transactional(readOnly = true)
    public Book getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found: " + id));
    }

    @Transactional(readOnly = true)
    public Page<Book> listByAuthor(String author, Pageable pageable) {
        return repo.findByAuthorIgnoreCase(author, pageable);
    }


    @Transactional(readOnly = true)
    public Page<Book> listByCategory(Category category, Pageable pageable) {
        return repo.findByCategory(category, pageable);
    }



    @Transactional
    public Book update(Long id, BookRequest req) {
        Book existing = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found: " + id));
          // If ISBN changes, verify uniqueness
        if (!existing.getIsbn().equals(req.isbn())) {
            repo.findByIsbn(req.isbn()).ifPresent(b -> {
                throw new DataIntegrityViolationException("ISBN already exists: " + req.isbn());
            });
        }
        BookMapper.updateEntity(existing, req);
        return repo.save(existing);
    }


    @Transactional
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new EntityNotFoundException("Book not found: " + id);
        }
        repo.deleteById(id);
    }

}

