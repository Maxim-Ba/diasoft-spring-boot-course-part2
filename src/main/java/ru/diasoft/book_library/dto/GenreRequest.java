package ru.diasoft.book_library.dto;

import jakarta.validation.constraints.NotBlank;

public record GenreRequest(
        @NotBlank(message = "Название жанра обязательно")
        String name
) {
}
