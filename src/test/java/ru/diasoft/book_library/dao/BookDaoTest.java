package ru.diasoft.book_library.dao;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import ru.diasoft.book_library.model.Book;

@SpringBootTest
@Transactional
class BookDaoTest {

    @Autowired
    private BookDao bookDao;

    @Test
    void findAll_returnsSeededBooks() {
        assertThat(bookDao.findAll())
                .hasSize(2)
                .extracting(Book::getTitle)
                .containsExactly("Война и мир", "Преступление и наказание");
    }

    @Test
    void findById_returnsBookWithAuthorAndGenreNames() {
        Book book = bookDao.findById(1L).orElseThrow();

        assertThat(book.getTitle()).isEqualTo("Война и мир");
        assertThat(book.getAuthorName()).isEqualTo("Толстой");
        assertThat(book.getGenreName()).isEqualTo("Роман");
    }

    @Test
    void findById_returnsEmptyWhenNotFound() {
        assertThat(bookDao.findById(999L)).isEmpty();
    }


}
