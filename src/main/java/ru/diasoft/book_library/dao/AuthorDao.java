package ru.diasoft.book_library.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import ru.diasoft.book_library.model.Author;

@Repository
public class AuthorDao {

    private final NamedParameterJdbcTemplate jdbc;

    public AuthorDao(NamedParameterJdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Author> findAll() {
        String sql = "SELECT id, name FROM authors ORDER BY id";
        return jdbc.query(sql, authorRowMapper());
    }

    public Optional<Author> findById(Long id) {
        String sql = "SELECT id, name FROM authors WHERE id = :id";
        List<Author> authors = jdbc.query(sql, new MapSqlParameterSource("id", id), authorRowMapper());
        return authors.stream().findFirst();
    }

    public Long insert(Author author) {
        String sql = "INSERT INTO authors (name) VALUES (:name)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(sql, new MapSqlParameterSource("name", author.getName()), keyHolder, new String[]{"id"});
        return keyHolder.getKey().longValue();
    }

    private RowMapper<Author> authorRowMapper() {
        return (rs, rowNum) -> {
            Author author = new Author();
            author.setId(rs.getLong("id"));
            author.setName(rs.getString("name"));
            return author;
        };
    }
}
