package ru.diasoft.booklibrary.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ru.diasoft.booklibrary.model.Author;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
