package com.todo.library.controller;


import com.todo.library.dto.BookRequest;
import com.todo.library.dto.BookResponse;
import com.todo.library.mapper.BookMapper;
import com.todo.library.model.Book;
import com.todo.library.model.Category;
import com.todo.library.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponse create(@Valid @RequestBody BookRequest request) {
        // Throws DuplicateIsbnException if ISBN already exists
        Book saved = service.create(request);
        return BookMapper.toResponse(saved);
    }

    @GetMapping("/{id}")
    public BookResponse getById(@PathVariable Long id) {
        // Throws BookNotFoundException if ID is not found
        Book book = service.getById(id);
        return BookMapper.toResponse(book);
    }

    @GetMapping("/author/{author}")
    public Page<BookResponse> getByAuthor(@PathVariable String author, Pageable pageable) {
        // Returns empty page if no books found; no exception needed
        Page<Book> books = service.listByAuthor(author, pageable);
        return books.map(BookMapper::toResponse);
    }

    @GetMapping
    public Page<BookResponse> listAll(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "20") int size,
                                      @RequestParam(required = false) String author,
                                      @RequestParam(required = false) Category category) {
        Pageable pageable = PageRequest.of(page, Math.min(size, 100), Sort.by("id").descending());

        if (author != null) {
            return service.listByAuthor(author, pageable).map(BookMapper::toResponse);
        } else if (category != null) {
            // Throws InvalidCategoryException if category is not valid (optional)
            return service.listByCategory(category, pageable).map(BookMapper::toResponse);
        } else {
            return service.listAll(pageable).map(BookMapper::toResponse);
        }
    }

    @PutMapping("/{id}")
    public BookResponse update(@PathVariable Long id, @Valid @RequestBody BookRequest request) {
        // Throws BookNotFoundException if ID is not found
        Book updated = service.update(id, request);
        return BookMapper.toResponse(updated);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        // Throws BookNotFoundException if ID is not found
        service.delete(id);
    }
}


