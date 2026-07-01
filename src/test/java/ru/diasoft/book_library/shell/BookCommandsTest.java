package ru.diasoft.book_library.shell;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class BookCommandsTest {

    @Autowired
    private BookCommands bookCommands;

    @Test
    void listBooks_containsSeededData() {
        String output = bookCommands.listBooks();

        assertThat(output)
                .contains("Война и мир")
                .contains("Преступление и наказание")
                .contains("Толстой");
    }

    @Test
    void getBook_returnsFormattedBook() {
        String output = bookCommands.getBook(1L);

        assertThat(output).isEqualTo("1: Война и мир [Толстой, Роман]");
    }

    @Test
    void getBook_returnsNotFoundMessage() {
        assertThat(bookCommands.getBook(999L)).isEqualTo("Книга не найдена");
    }

    @Test
    void addBook_returnsIdMessage() {
        String output = bookCommands.addBook("Идиот", 2L, 1L);

        assertThat(output).startsWith("Книга добавлена, id=");
    }


    
}
