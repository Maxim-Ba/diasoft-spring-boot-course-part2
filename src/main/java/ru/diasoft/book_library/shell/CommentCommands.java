package ru.diasoft.book_library.shell;

import java.util.stream.Collectors;

import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;

import ru.diasoft.book_library.model.Comment;
import ru.diasoft.book_library.service.CommentService;

@ShellComponent
public class CommentCommands {

    private final CommentService commentService;

    public CommentCommands(CommentService commentService) {
        this.commentService = commentService;
    }

    @ShellMethod(key = "comment-list", value = "Показать все комментарии")
    public String listComments() {
        var comments = commentService.findAll();
        if (comments.isEmpty()) {
            return "Комментариев нет";
        }
        return comments.stream()
                .map(this::formatComment)
                .collect(Collectors.joining("\n"));
    }

    @ShellMethod(key = "comment-get", value = "Комментарий по id")
    public String getComment(long id) {
        return commentService.findById(id)
                .map(this::formatComment)
                .orElse("Комментарий не найден");
    }

    @ShellMethod(key = "comment-list-by-book", value = "Комментарии к книге")
    public String listCommentsByBook(long bookId) {
        var comments = commentService.findByBookId(bookId);
        if (comments.isEmpty()) {
            return "Комментариев нет";
        }
        return comments.stream()
                .map(this::formatComment)
                .collect(Collectors.joining("\n"));
    }

    @ShellMethod(key = "comment-add", value = "Добавить комментарий")
    public String addComment(String text, long bookId) {
        try {
            Comment comment = commentService.create(text, bookId);
            return "Комментарий добавлен, id=" + comment.getId();
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }

    @ShellMethod(key = "comment-update", value = "Обновить комментарий")
    public String updateComment(long id, String text) {
        boolean updated = commentService.update(id, text);
        return updated ? "Комментарий обновлён" : "Комментарий не найден";
    }

    @ShellMethod(key = "comment-delete", value = "Удалить комментарий")
    public String deleteComment(long id) {
        boolean deleted = commentService.delete(id);
        return deleted ? "Комментарий удалён" : "Комментарий не найден";
    }

    private String formatComment(Comment comment) {
        return String.format("%d [книга %d]: %s",
                comment.getId(), comment.getBook().getId(), comment.getText());
    }
}
