package ru.diasoft.book_library.shell;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class GenreCommandsTest {

    @Autowired
    private GenreCommands genreCommands;

    @Test
    void listGenres_containsSeededData() {
        String output = genreCommands.listGenres();

        assertThat(output)
                .contains("1: Роман")
                .contains("2: Классика");
    }

    @Test
    void getGenre_returnsFormattedGenre() {
        assertThat(genreCommands.getGenre(1L)).isEqualTo("1: Роман");
    }

    @Test
    void getGenre_returnsNotFoundMessage() {
        assertThat(genreCommands.getGenre(999L)).isEqualTo("Жанр не найден");
    }

    @Test
    void addGenre_returnsIdMessage() {
        String output = genreCommands.addGenre("Поэзия");

        assertThat(output).startsWith("Жанр добавлен, id=");
    }
}
