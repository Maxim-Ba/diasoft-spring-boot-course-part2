package ru.diasoft.book_library.repository;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import ru.diasoft.book_library.model.Book;

@SpringBootTest
@Transactional
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Test
    void findAllWithDetails_returnsSeededBooksWithAuthorAndGenre() {
        assertThat(bookRepository.findAllWithDetails())
                .hasSize(2)
                .extracting(Book::getTitle)
                .containsExactly("Война и мир", "Преступление и наказание");

        Book book = bookRepository.findAllWithDetails().get(0);
        assertThat(book.getAuthor().getName()).isEqualTo("Толстой");
        assertThat(book.getGenre().getName()).isEqualTo("Роман");
    }

    @Test
    void findWithDetailsById_returnsBookWithAuthorAndGenreNames() {
        Book book = bookRepository.findWithDetailsById(1L).orElseThrow();

        assertThat(book.getTitle()).isEqualTo("Война и мир");
        assertThat(book.getAuthor().getName()).isEqualTo("Толстой");
        assertThat(book.getGenre().getName()).isEqualTo("Роман");
    }

    @Test
    void findWithDetailsById_returnsEmptyWhenNotFound() {
        assertThat(bookRepository.findWithDetailsById(999L)).isEmpty();
    }
}
