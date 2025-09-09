package com.todo.library.dto;

import com.todo.library.model.Category;

import java.time.LocalDate;

public record BookResponse(
        Long id,
        String title,
        String author,
        String isbn,
        LocalDate publicationDate,
        Category category
) {}
