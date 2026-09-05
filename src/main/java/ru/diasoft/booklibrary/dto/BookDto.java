package ru.diasoft.booklibrary.dto;

import ru.diasoft.booklibrary.model.Book;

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
