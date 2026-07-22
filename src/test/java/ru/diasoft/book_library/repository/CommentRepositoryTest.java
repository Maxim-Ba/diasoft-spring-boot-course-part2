package ru.diasoft.book_library.repository;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import ru.diasoft.book_library.model.Book;
import ru.diasoft.book_library.model.Comment;

@SpringBootTest
@Transactional
class CommentRepositoryTest {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private BookRepository bookRepository;

    @Test
    void findAllWithBook_returnsSeededCommentsWithBook() {
        assertThat(commentRepository.findAllWithBook())
                .hasSize(1)
                .first()
                .satisfies(comment -> {
                    assertThat(comment.getText()).isEqualTo("Классика русской литературы");
                    assertThat(comment.getBook().getTitle()).isEqualTo("Война и мир");
                });
    }

    @Test
    void findWithBookById_returnsCommentWithBookTitle() {
        Comment comment = commentRepository.findWithBookById(1L).orElseThrow();

        assertThat(comment.getText()).isEqualTo("Классика русской литературы");
        assertThat(comment.getBook().getTitle()).isEqualTo("Война и мир");
    }

    @Test
    void findWithBookById_returnsEmptyWhenNotFound() {
        assertThat(commentRepository.findWithBookById(999L)).isEmpty();
    }

    @Test
    void findByBook_Id_returnsSeededComment() {
        assertThat(commentRepository.findByBook_Id(1L))
                .hasSize(1)
                .first()
                .extracting(Comment::getText)
                .isEqualTo("Классика русской литературы");
    }

    @Test
    void save_persistsNewComment() {
        Book book = bookRepository.findById(2L).orElseThrow();

        Comment comment = new Comment();
        comment.setText("Глубокий психологический роман");
        comment.setBook(book);

        Comment saved = commentRepository.save(comment);

        assertThat(commentRepository.findByBook_Id(2L))
                .extracting(Comment::getText)
                .contains("Глубокий психологический роман");
        assertThat(saved.getId()).isNotNull();
    }

    @Test
    void save_updatesExistingComment() {
        Comment comment = commentRepository.findWithBookById(1L).orElseThrow();
        comment.setText("Обновлённый комментарий");

        commentRepository.save(comment);

        assertThat(commentRepository.findWithBookById(1L).orElseThrow().getText())
                .isEqualTo("Обновлённый комментарий");
    }

    @Test
    void deleteById_removesComment() {
        commentRepository.deleteById(1L);

        assertThat(commentRepository.findById(1L)).isEmpty();
    }
}
