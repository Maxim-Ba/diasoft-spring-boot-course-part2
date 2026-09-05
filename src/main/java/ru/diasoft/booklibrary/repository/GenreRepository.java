package ru.diasoft.booklibrary.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ru.diasoft.booklibrary.model.Genre;

public interface GenreRepository extends JpaRepository<Genre, Long> {
}
