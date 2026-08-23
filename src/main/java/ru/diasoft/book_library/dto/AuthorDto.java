package ru.diasoft.book_library.dto;

import ru.diasoft.book_library.model.Author;

public record AuthorDto(Long id, String name) {

    public static AuthorDto from(Author author) {
        return new AuthorDto(author.getId(), author.getName());
    }
}
