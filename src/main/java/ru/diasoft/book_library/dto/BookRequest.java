package ru.diasoft.book_library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BookRequest(
        @NotBlank(message = "Название обязательно")
        String title,

        @NotNull(message = "Автор обязателен")
        @Positive(message = "Идентификатор автора должен быть положительным")
        Long authorId,

        @NotNull(message = "Жанр обязателен")
        @Positive(message = "Идентификатор жанра должен быть положительным")
        Long genreId
) {
}
