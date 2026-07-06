package ru.diasoft.book_library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ru.diasoft.book_library.model.Author;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
