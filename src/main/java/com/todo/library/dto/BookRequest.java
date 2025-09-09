package com.todo.library.dto;

import com.todo.library.model.Category;
import jakarta.validation.constraints.*;
import java.time.LocalDate;


public record BookRequest(
        @NotBlank
        String title,
        @NotBlank
        String author,
        @NotBlank
        String isbn,
        @NotNull
        LocalDate publicationDate,
        @NotNull
        Category category
) {}
