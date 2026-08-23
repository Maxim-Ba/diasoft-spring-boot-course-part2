package ru.diasoft.book_library.dto;

import ru.diasoft.book_library.model.Book;

public record BookDto(Long id, String title, AuthorDto author, GenreDto genre) {

    public static BookDto from(Book book) {
        return new BookDto(
                book.getId(),
                book.getTitle(),
                AuthorDto.from(book.getAuthor()),
                GenreDto.from(book.getGenre())
        );
    }
}
