package ru.diasoft.book_library.repository;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import ru.diasoft.book_library.model.Author;

@SpringBootTest
@Transactional
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    void findAll_returnsSeededAuthors() {
        assertThat(authorRepository.findAll())
                .hasSize(2)
                .extracting(Author::getName)
                .containsExactlyInAnyOrder("Толстой", "Достоевский");
    }

    @Test
    void findById_returnsAuthor() {
        Author author = authorRepository.findById(1L).orElseThrow();

        assertThat(author.getName()).isEqualTo("Толстой");
    }

    @Test
    void save_persistsNewAuthor() {
        Author author = new Author();
        author.setName("Пушкин");

        Author saved = authorRepository.save(author);

        assertThat(authorRepository.findById(saved.getId()).orElseThrow().getName()).isEqualTo("Пушкин");
    }
}
