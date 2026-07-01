package ru.diasoft.book_library.model;

import lombok.Data;

@Data
public class Book {
    private Long id;
    private String title;
    private Long authorId;
    private Long genreId;
    private String authorName;
    private String genreName;
}