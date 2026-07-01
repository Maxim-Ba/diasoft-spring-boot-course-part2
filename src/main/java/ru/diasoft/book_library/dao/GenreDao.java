package ru.diasoft.book_library.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import ru.diasoft.book_library.model.Genre;

@Repository
public class GenreDao {

    private final NamedParameterJdbcTemplate jdbc;

    public GenreDao(NamedParameterJdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Genre> findAll() {
        String sql = "SELECT id, name FROM genres ORDER BY id";
        return jdbc.query(sql, genreRowMapper());
    }

    public Optional<Genre> findById(Long id) {
        String sql = "SELECT id, name FROM genres WHERE id = :id";
        List<Genre> genres = jdbc.query(sql, new MapSqlParameterSource("id", id), genreRowMapper());
        return genres.stream().findFirst();
    }

    public Long insert(Genre genre) {
        String sql = "INSERT INTO genres (name) VALUES (:name)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbc.update(sql, new MapSqlParameterSource("name", genre.getName()), keyHolder, new String[]{"id"});
        return keyHolder.getKey().longValue();
    }

    private RowMapper<Genre> genreRowMapper() {
        return (rs, rowNum) -> {
            Genre genre = new Genre();
            genre.setId(rs.getLong("id"));
            genre.setName(rs.getString("name"));
            return genre;
        };
    }
}
