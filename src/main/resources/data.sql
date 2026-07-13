-- for tests
INSERT INTO authors (name) VALUES ('Толстой'), ('Достоевский');
INSERT INTO genres (name) VALUES ('Роман'), ('Классика');
INSERT INTO books (title, author_id, genre_id)
VALUES ('Война и мир', 1, 1), ('Преступление и наказание', 2, 1);
INSERT INTO comments (text, book_id) VALUES ('Классика русской литературы', 1);