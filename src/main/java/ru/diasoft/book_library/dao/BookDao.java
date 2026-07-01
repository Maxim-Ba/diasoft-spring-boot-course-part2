package ru.diasoft.book_library.dao;

import java.util.List;

import org.springframework.jdbc.core.RowMapper;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import ru.diasoft.book_library.model.Book;

@Repository
public class BookDao {
    private final NamedParameterJdbcTemplate jdbc;

    public BookDao(NamedParameterJdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Book> findAll() {
        String sql = "SELECT id, title, author_id, genre_id FROM books";
        return jdbc.query(sql, bookRowMapper());
    }

    public Long insert(Book book) {
        String sql = """
                INSERT INTO books (title, author_id, genre_id)
                VALUES (:title, :authorId, :genreId)
                """;
        // KeyHolder - получить LAST_INSERT_ID после INSERT
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(sql, new MapSqlParameterSource()
                .addValue("title", book.getTitle())
                .addValue("authorId", book.getAuthorId())
                .addValue("genreId", book.getGenreId()), keyHolder, new String[] { "id" });
        return keyHolder.getKey().longValue();
    }

    public void update(Book book) {
        String sql = """
                UPDATE books SET title = :title, author_id = :authorId, genre_id = :genreId WHERE id = :id
                """;
        jdbc.update(sql, new MapSqlParameterSource()
                .addValue("id", book.getId())
                .addValue("title", book.getTitle())
                .addValue("authorId", book.getAuthorId())
                .addValue("genreId", book.getGenreId()));
    }

    public void deleteById(Long id) {
        String sql = "DELETE FROM books WHERE id = :id";
        jdbc.update(sql, new MapSqlParameterSource("id", id));
    }

    private RowMapper<Book> bookRowMapper() {
        return (rs, rowNum) -> {
            Book b = new Book();
            b.setId(rs.getLong("id"));
            b.setTitle(rs.getString("title"));
            b.setAuthorId(rs.getLong("author_id"));
            b.setGenreId(rs.getLong("genre_id"));
            return b;
        };
    }

    public Book findById(Long id) {
        String sql = "SELECT id, title, author_id, genre_id FROM books WHERE id = :id";
        return jdbc.queryForObject(sql, new MapSqlParameterSource("id", id), bookRowMapper());
    }
}
