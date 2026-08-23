package ru.diasoft.book_library.dto;

import jakarta.validation.constraints.NotBlank;

public record AuthorRequest(
        @NotBlank(message = "Имя автора обязательно")
        String name
) {
}
