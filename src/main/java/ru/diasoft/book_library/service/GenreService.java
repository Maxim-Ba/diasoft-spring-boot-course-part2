package ru.diasoft.book_library.service;

import java.util.List;
import java.util.Optional;

import ru.diasoft.book_library.model.Genre;

public interface GenreService {

    List<Genre> findAll();

    Optional<Genre> findById(Long id);

    Genre create(String name);
}
