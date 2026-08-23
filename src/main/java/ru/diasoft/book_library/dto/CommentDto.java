package ru.diasoft.book_library.dto;

import ru.diasoft.book_library.model.Comment;

public record CommentDto(Long id, String text, Long bookId) {

    public static CommentDto from(Comment comment) {
        return new CommentDto(comment.getId(), comment.getText(), comment.getBook().getId());
    }
}
