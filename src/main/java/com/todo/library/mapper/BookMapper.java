package com.todo.library.mapper;


import com.todo.library.dto.BookRequest;
import com.todo.library.dto.BookResponse;
import com.todo.library.model.Book;

public class BookMapper {
    public static Book toEntity(BookRequest r) {
        return Book.builder()
                .title(r.title())
                .author(r.author())
                .isbn(r.isbn())
                .publicationDate(r.publicationDate())
                .category(r.category())
                .build();
    }


    public static void updateEntity(Book entity, BookRequest r) {
        entity.setTitle(r.title());
        entity.setAuthor(r.author());
        entity.setIsbn(r.isbn());
        entity.setPublicationDate(r.publicationDate());
        entity.setCategory(r.category());
    }


    public static BookResponse toResponse(Book b) {
        return new BookResponse(
                b.getId(),
                b.getTitle(),
                b.getAuthor(),
                b.getIsbn(),
                b.getPublicationDate(),
                b.getCategory()
        );
    }
}
