package ru.diasoft.book_library.service;

import java.util.List;
import java.util.Optional;

import ru.diasoft.book_library.model.Comment;

public interface CommentService {

    List<Comment> findAll();

    Optional<Comment> findById(Long id);

    List<Comment> findByBookId(Long bookId);

    Comment create(String text, Long bookId);

    boolean update(Long id, String text);

    boolean delete(Long id);
}
