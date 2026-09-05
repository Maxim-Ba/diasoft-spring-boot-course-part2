package ru.diasoft.booklibrary.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CommentRequest(
        @NotBlank(message = "Текст комментария обязателен")
        @Size(max = 1000, message = "Текст комментария не длиннее 1000 символов")
        String text
) {
}
