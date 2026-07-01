package ru.diasoft.book_library.shell;

import java.util.stream.Collectors;

import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;

import ru.diasoft.book_library.dao.GenreDao;
import ru.diasoft.book_library.model.Genre;

@ShellComponent
public class GenreCommands {

    private final GenreDao genreDao;

    public GenreCommands(GenreDao genreDao) {
        this.genreDao = genreDao;
    }

    @ShellMethod(key = "genre-list", value = "Показать все жанры")
    public String listGenres() {
        var genres = genreDao.findAll();
        if (genres.isEmpty()) {
            return "Жанров нет";
        }
        return genres.stream()
                .map(g -> String.format("%d: %s", g.getId(), g.getName()))
                .collect(Collectors.joining("\n"));
    }

    @ShellMethod(key = "genre-get", value = "Жанр по id")
    public String getGenre(long id) {
        return genreDao.findById(id)
                .map(g -> String.format("%d: %s", g.getId(), g.getName()))
                .orElse("Жанр не найден");
    }

    @ShellMethod(key = "genre-add", value = "Добавить жанр")
    public String addGenre(String name) {
        Genre genre = new Genre();
        genre.setName(name);
        Long id = genreDao.insert(genre);
        return "Жанр добавлен, id=" + id;
    }
}
