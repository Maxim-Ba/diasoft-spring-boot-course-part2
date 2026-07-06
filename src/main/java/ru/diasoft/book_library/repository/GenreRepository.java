package ru.diasoft.book_library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ru.diasoft.book_library.model.Genre;

public interface GenreRepository extends JpaRepository<Genre, Long> {
}
