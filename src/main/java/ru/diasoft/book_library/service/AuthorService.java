package ru.diasoft.book_library.service;

import java.util.List;
import java.util.Optional;

import ru.diasoft.book_library.model.Author;

public interface AuthorService {

    List<Author> findAll();

    Optional<Author> findById(Long id);

    Author create(String name);
}
