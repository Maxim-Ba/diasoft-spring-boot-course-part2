package ru.diasoft.book_library.shell;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class AuthorCommandsTest {

    @Autowired
    private AuthorCommands authorCommands;

    @Test
    void listAuthors_containsSeededData() {
        String output = authorCommands.listAuthors();

        assertThat(output)
                .contains("1: Толстой")
                .contains("2: Достоевский");
    }

    @Test
    void getAuthor_returnsFormattedAuthor() {
        assertThat(authorCommands.getAuthor(1L)).isEqualTo("1: Толстой");
    }

    @Test
    void getAuthor_returnsNotFoundMessage() {
        assertThat(authorCommands.getAuthor(999L)).isEqualTo("Автор не найден");
    }

    @Test
    void addAuthor_returnsIdMessage() {
        String output = authorCommands.addAuthor("Пушкин");

        assertThat(output).startsWith("Автор добавлен, id=");
    }
}
