package ru.diasoft.booklibrary.dto;

import ru.diasoft.booklibrary.model.Genre;

public record GenreDto(Long id, String name) {

    public static GenreDto from(Genre genre) {
        return new GenreDto(genre.getId(), genre.getName());
    }
}
