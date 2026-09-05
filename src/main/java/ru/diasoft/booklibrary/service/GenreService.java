package ru.diasoft.booklibrary.service;

import java.util.List;
import java.util.Optional;

import ru.diasoft.booklibrary.model.Genre;

public interface GenreService {

    List<Genre> findAll();

    Optional<Genre> findById(Long id);

    Genre create(String name);
}
