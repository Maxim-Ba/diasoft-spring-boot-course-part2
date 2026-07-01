package ru.diasoft.book_library.shell;

import java.util.stream.Collectors;

import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;

import ru.diasoft.book_library.dao.BookDao;
import ru.diasoft.book_library.model.Book;

@ShellComponent
public class BookCommands {

    private final BookDao bookDao;

    public BookCommands(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    @ShellMethod(key = "book-list", value = "Показать все книги")
    public String listBooks() {
        var books = bookDao.findAll();
        if (books.isEmpty()) {
            return "Книг нет";
        }
        return books.stream()
                .map(this::formatBook)
                .collect(Collectors.joining("\n"));
    }

    @ShellMethod(key = "book-get", value = "Книга по id")
    public String getBook(long id) {
        return bookDao.findById(id)
                .map(this::formatBook)
                .orElse("Книга не найдена");
    }

    @ShellMethod(key = "book-add", value = "Добавить книгу")
    public String addBook(String title, long authorId, long genreId) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthorId(authorId);
        book.setGenreId(genreId);
        Long id = bookDao.insert(book);
        return "Книга добавлена, id=" + id;
    }

    @ShellMethod(key = "book-update", value = "Обновить книгу")
    public String updateBook(long id, String title, long authorId, long genreId) {
        Book book = new Book();
        book.setId(id);
        book.setTitle(title);
        book.setAuthorId(authorId);
        book.setGenreId(genreId);
        int updated = bookDao.update(book);
        return updated > 0 ? "Книга обновлена" : "Книга не найдена";
    }

    @ShellMethod(key = "book-delete", value = "Удалить книгу")
    public String deleteBook(long id) {
        int deleted = bookDao.deleteById(id);
        return deleted > 0 ? "Книга удалена" : "Книга не найдена";
    }

    private String formatBook(Book book) {
        return String.format("%d: %s [%s, %s]",
                book.getId(), book.getTitle(), book.getAuthorName(), book.getGenreName());
    }
}
