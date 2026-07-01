package ru.diasoft.book_library.dao;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import ru.diasoft.book_library.model.Genre;

@SpringBootTest
@Transactional
class GenreDaoTest {

    @Autowired
    private GenreDao genreDao;

    @Test
    void findAll_returnsSeededGenres() {
        assertThat(genreDao.findAll())
                .hasSize(2)
                .extracting(Genre::getName)
                .containsExactly("Роман", "Классика");
    }

    @Test
    void findById_returnsGenre() {
        Genre genre = genreDao.findById(1L).orElseThrow();

        assertThat(genre.getName()).isEqualTo("Роман");
    }

    @Test
    void findById_returnsEmptyWhenNotFound() {
        assertThat(genreDao.findById(999L)).isEmpty();
    }

    @Test
    void insert_persistsNewGenre() {
        Genre genre = new Genre();
        genre.setName("Драма");

        Long id = genreDao.insert(genre);

        assertThat(genreDao.findById(id).orElseThrow().getName()).isEqualTo("Драма");
    }
}
