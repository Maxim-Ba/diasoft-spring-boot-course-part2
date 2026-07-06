package ru.diasoft.book_library.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ru.diasoft.book_library.model.Author;
import ru.diasoft.book_library.model.Book;
import ru.diasoft.book_library.model.Genre;
import ru.diasoft.book_library.repository.AuthorRepository;
import ru.diasoft.book_library.repository.BookRepository;
import ru.diasoft.book_library.repository.GenreRepository;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final GenreRepository genreRepository;

    public BookService(BookRepository bookRepository,
                       AuthorRepository authorRepository,
                       GenreRepository genreRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.genreRepository = genreRepository;
    }

    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAllWithDetails();
    }

    @Transactional(readOnly = true)
    public Optional<Book> findById(Long id) {
        return bookRepository.findWithDetailsById(id);
    }

    @Transactional
    public Book create(String title, Long authorId, Long genreId) {
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("Автор не найден: " + authorId));
        Genre genre = genreRepository.findById(genreId)
                .orElseThrow(() -> new IllegalArgumentException("Жанр не найден: " + genreId));

        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setGenre(genre);
        return bookRepository.save(book);
    }

    @Transactional
    public boolean update(Long id, String title, Long authorId, Long genreId) {
        Optional<Book> bookOpt = bookRepository.findById(id);
        if (bookOpt.isEmpty()) {
            return false;
        }

        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("Автор не найден: " + authorId));
        Genre genre = genreRepository.findById(genreId)
                .orElseThrow(() -> new IllegalArgumentException("Жанр не найден: " + genreId));

        Book book = bookOpt.get();
        book.setTitle(title);
        book.setAuthor(author);
        book.setGenre(genre);
        bookRepository.save(book);
        return true;
    }

    @Transactional
    public boolean delete(Long id) {
        if (!bookRepository.existsById(id)) {
            return false;
        }
        bookRepository.deleteById(id);
        return true;
    }
}
