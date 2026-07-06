package ru.diasoft.book_library.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import ru.diasoft.book_library.model.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    @Query("SELECT c FROM Comment c JOIN FETCH c.book ORDER BY c.id")
    List<Comment> findAllWithBook();

    @Query("SELECT c FROM Comment c JOIN FETCH c.book WHERE c.id = :id")
    Optional<Comment> findWithBookById(@Param("id") Long id);

    @Query("SELECT c FROM Comment c JOIN FETCH c.book WHERE c.book.id = :bookId ORDER BY c.id")
    List<Comment> findByBook_Id(@Param("bookId") Long bookId);
}
