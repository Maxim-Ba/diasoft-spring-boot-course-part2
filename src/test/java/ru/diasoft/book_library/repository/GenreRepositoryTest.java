package ru.diasoft.book_library.repository;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import ru.diasoft.book_library.model.Genre;

@SpringBootTest
@Transactional
class GenreRepositoryTest {

    @Autowired
    private GenreRepository genreRepository;

    @Test
    void findAll_returnsSeededGenres() {
        assertThat(genreRepository.findAll())
                .hasSize(2)
                .extracting(Genre::getName)
                .containsExactlyInAnyOrder("Роман", "Классика");
    }

    @Test
    void findById_returnsGenre() {
        Genre genre = genreRepository.findById(1L).orElseThrow();

        assertThat(genre.getName()).isEqualTo("Роман");
    }

    @Test
    void findById_returnsEmptyWhenNotFound() {
        assertThat(genreRepository.findById(999L)).isEmpty();
    }

    @Test
    void save_persistsNewGenre() {
        Genre genre = new Genre();
        genre.setName("Драма");

        Genre saved = genreRepository.save(genre);

        assertThat(genreRepository.findById(saved.getId()).orElseThrow().getName()).isEqualTo("Драма");
    }
}
