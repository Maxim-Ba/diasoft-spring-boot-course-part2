package ru.diasoft.booklibrary.dto;

import jakarta.validation.constraints.NotBlank;

public record GenreRequest(
        @NotBlank(message = "Название жанра обязательно")
        String name
) {
}
