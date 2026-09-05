package ru.diasoft.booklibrary.dto;

import ru.diasoft.booklibrary.model.Author;

public record AuthorDto(Long id, String name) {

    public static AuthorDto from(Author author) {
        return new AuthorDto(author.getId(), author.getName());
    }
}
