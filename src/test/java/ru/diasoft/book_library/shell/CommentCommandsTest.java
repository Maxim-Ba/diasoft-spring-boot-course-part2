package ru.diasoft.book_library.shell;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class CommentCommandsTest {

    @Autowired
    private CommentCommands commentCommands;

    @Test
    void listComments_containsSeededData() {
        String output = commentCommands.listComments();

        assertThat(output).contains("Классика русской литературы");
    }

    @Test
    void getComment_returnsFormattedComment() {
        String output = commentCommands.getComment(1L);

        assertThat(output).contains("1 [книга 1]: Классика русской литературы");
    }

    @Test
    void getComment_returnsNotFoundMessage() {
        assertThat(commentCommands.getComment(999L)).isEqualTo("Комментарий не найден");
    }

    @Test
    void listCommentsByBook_returnsCommentsForBook() {
        String output = commentCommands.listCommentsByBook(1L);

        assertThat(output).contains("Классика русской литературы");
    }

    @Test
    void addComment_returnsIdMessage() {
        String output = commentCommands.addComment("Новый комментарий", 2L);

        assertThat(output).startsWith("Комментарий добавлен, id=");
    }

    @Test
    void updateComment_returnsUpdatedMessage() {
        String output = commentCommands.updateComment(1L, "Обновлённый текст");

        assertThat(output).isEqualTo("Комментарий обновлён");
    }

    @Test
    void deleteComment_returnsDeletedMessage() {
        String output = commentCommands.deleteComment(1L);

        assertThat(output).isEqualTo("Комментарий удалён");
    }
}
