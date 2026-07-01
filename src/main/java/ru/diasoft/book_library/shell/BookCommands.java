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
        return bookDao.findAll().stream()
            .map(b -> String.format("%d: %s (%s, %s)", b.getId(), b.getTitle(), b.getAuthorId(), b.getGenreId()))
            .collect(Collectors.joining("\n"));
    }

    @ShellMethod(key = "book-get", value = "Книга по id")
    public String getBook(long id) { 
        Book book = bookDao.findById(id);
        return book != null ? String.format("%d: %s (%s, %s)", book.getId(), book.getTitle(), book.getAuthorId(), book.getGenreId()) : "Книга не найдена";
    }

    @ShellMethod(key = "book-add", value = "Добавить книгу")
    public String addBook(String title, long authorId, long genreId) { 
        Book book = new Book();
        book.setTitle(title);
        book.setAuthorId(authorId);
        book.setGenreId(genreId);
        bookDao.insert(book);
        return "Книга добавлена";
    }

    @ShellMethod(key = "book-update", value = "Обновить книгу")
    public String updateBook(long id, String title, long authorId, long genreId) { 
        Book book = new Book();
        book.setId(id);
        book.setTitle(title);
        book.setAuthorId(authorId);
        book.setGenreId(genreId);
        bookDao.update(book);
        return "Книга обновлена";
    }

    @ShellMethod(key = "book-delete", value = "Удалить книгу")
    public String deleteBook(long id) { 
        bookDao.deleteById(id);
        return "Книга удалена";
    }
}
