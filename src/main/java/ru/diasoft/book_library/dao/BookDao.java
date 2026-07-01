package ru.diasoft.book_library.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import ru.diasoft.book_library.model.Book;

@Repository
public class BookDao {

    private static final String SELECT_WITH_NAMES = """
            SELECT b.id, b.title, b.author_id, b.genre_id, a.name AS author_name, g.name AS genre_name
            FROM books b
            JOIN authors a ON b.author_id = a.id
            JOIN genres g ON b.genre_id = g.id
            """;

    private final NamedParameterJdbcTemplate jdbc;

    public BookDao(NamedParameterJdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Book> findAll() {
        String sql = SELECT_WITH_NAMES + " ORDER BY b.id";
        return jdbc.query(sql, bookRowMapper());
    }

    public Optional<Book> findById(Long id) {
        String sql = SELECT_WITH_NAMES + " WHERE b.id = :id";
        List<Book> books = jdbc.query(sql, new MapSqlParameterSource("id", id), bookRowMapper());
        return books.stream().findFirst();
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
                .addValue("genreId", book.getGenreId()), keyHolder, new String[]{"id"});
        return keyHolder.getKey().longValue();
    }

    public int update(Book book) {
        String sql = """
                UPDATE books SET title = :title, author_id = :authorId, genre_id = :genreId WHERE id = :id
                """;
        return jdbc.update(sql, new MapSqlParameterSource()
                .addValue("id", book.getId())
                .addValue("title", book.getTitle())
                .addValue("authorId", book.getAuthorId())
                .addValue("genreId", book.getGenreId()));
    }

    public int deleteById(Long id) {
        String sql = "DELETE FROM books WHERE id = :id";
        return jdbc.update(sql, new MapSqlParameterSource("id", id));
    }

    private RowMapper<Book> bookRowMapper() {
        return (rs, rowNum) -> {
            Book b = new Book();
            b.setId(rs.getLong("id"));
            b.setTitle(rs.getString("title"));
            b.setAuthorId(rs.getLong("author_id"));
            b.setGenreId(rs.getLong("genre_id"));
            b.setAuthorName(rs.getString("author_name"));
            b.setGenreName(rs.getString("genre_name"));
            return b;
        };
    }
}
