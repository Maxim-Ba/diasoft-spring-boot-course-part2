package ru.diasoft.book_library.dto;

import ru.diasoft.book_library.model.Genre;

public record GenreDto(Long id, String name) {

    public static GenreDto from(Genre genre) {
        return new GenreDto(genre.getId(), genre.getName());
    }
}
