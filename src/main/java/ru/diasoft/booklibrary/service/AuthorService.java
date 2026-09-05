package ru.diasoft.booklibrary.service;

import java.util.List;
import java.util.Optional;

import ru.diasoft.booklibrary.model.Author;

public interface AuthorService {

    List<Author> findAll();

    Optional<Author> findById(Long id);

    Author create(String name);
}
