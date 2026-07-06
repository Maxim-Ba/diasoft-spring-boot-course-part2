package ru.diasoft.book_library.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import ru.diasoft.book_library.model.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("SELECT b FROM Book b JOIN FETCH b.author JOIN FETCH b.genre ORDER BY b.id")
    List<Book> findAllWithDetails();

    @Query("SELECT b FROM Book b JOIN FETCH b.author JOIN FETCH b.genre WHERE b.id = :id")
    Optional<Book> findWithDetailsById(@Param("id") Long id);
}
