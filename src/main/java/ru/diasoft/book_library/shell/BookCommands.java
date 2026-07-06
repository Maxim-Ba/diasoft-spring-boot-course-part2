package ru.diasoft.book_library.shell;

import java.util.stream.Collectors;

import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;

import ru.diasoft.book_library.model.Book;
import ru.diasoft.book_library.service.BookService;

@ShellComponent
public class BookCommands {

    private final BookService bookService;

    public BookCommands(BookService bookService) {
        this.bookService = bookService;
    }

    @ShellMethod(key = "book-list", value = "Показать все книги")
    public String listBooks() {
        var books = bookService.findAll();
        if (books.isEmpty()) {
            return "Книг нет";
        }
        return books.stream()
                .map(this::formatBook)
                .collect(Collectors.joining("\n"));
    }

    @ShellMethod(key = "book-get", value = "Книга по id")
    public String getBook(long id) {
        return bookService.findById(id)
                .map(this::formatBook)
                .orElse("Книга не найдена");
    }

    @ShellMethod(key = "book-add", value = "Добавить книгу")
    public String addBook(String title, long authorId, long genreId) {
        try {
            Book book = bookService.create(title, authorId, genreId);
            return "Книга добавлена, id=" + book.getId();
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }

    @ShellMethod(key = "book-update", value = "Обновить книгу")
    public String updateBook(long id, String title, long authorId, long genreId) {
        try {
            boolean updated = bookService.update(id, title, authorId, genreId);
            return updated ? "Книга обновлена" : "Книга не найдена";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }

    @ShellMethod(key = "book-delete", value = "Удалить книгу")
    public String deleteBook(long id) {
        boolean deleted = bookService.delete(id);
        return deleted ? "Книга удалена" : "Книга не найдена";
    }

    private String formatBook(Book book) {
        return String.format("%d: %s [%s, %s]",
                book.getId(), book.getTitle(), book.getAuthor().getName(), book.getGenre().getName());
    }
}
