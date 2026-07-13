package ru.diasoft.book_library.service;

import java.util.List;
import java.util.Optional;

import ru.diasoft.book_library.model.Book;

public interface BookService {

    List<Book> findAll();

    Optional<Book> findById(Long id);

    Book create(String title, Long authorId, Long genreId);

    boolean update(Long id, String title, Long authorId, Long genreId);

    boolean delete(Long id);
}
