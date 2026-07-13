package ru.diasoft.book_library.shell;

import java.util.stream.Collectors;

import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;

import ru.diasoft.book_library.model.Genre;
import ru.diasoft.book_library.service.GenreService;

@ShellComponent
public class GenreCommands {

    private final GenreService genreService;

    public GenreCommands(GenreService genreService) {
        this.genreService = genreService;
    }

    @ShellMethod(key = "genre-list", value = "Показать все жанры")
    public String listGenres() {
        var genres = genreService.findAll();
        if (genres.isEmpty()) {
            return "Жанров нет";
        }
        return genres.stream()
                .map(g -> String.format("%d: %s", g.getId(), g.getName()))
                .collect(Collectors.joining("\n"));
    }

    @ShellMethod(key = "genre-get", value = "Жанр по id")
    public String getGenre(long id) {
        return genreService.findById(id)
                .map(g -> String.format("%d: %s", g.getId(), g.getName()))
                .orElse("Жанр не найден");
    }

    @ShellMethod(key = "genre-add", value = "Добавить жанр")
    public String addGenre(String name) {
        Genre genre = genreService.create(name);
        return "Жанр добавлен, id=" + genre.getId();
    }
}
