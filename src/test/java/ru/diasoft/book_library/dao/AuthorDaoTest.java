package ru.diasoft.book_library.dao;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import ru.diasoft.book_library.model.Author;

@SpringBootTest
@Transactional
class AuthorDaoTest {

    @Autowired
    private AuthorDao authorDao;

    @Test
    void findAll_returnsSeededAuthors() {
        assertThat(authorDao.findAll())
                .hasSize(2)
                .extracting(Author::getName)
                .containsExactly("Толстой", "Достоевский");
    }

    @Test
    void findById_returnsAuthor() {
        Author author = authorDao.findById(1L).orElseThrow();

        assertThat(author.getName()).isEqualTo("Толстой");
    }
}
