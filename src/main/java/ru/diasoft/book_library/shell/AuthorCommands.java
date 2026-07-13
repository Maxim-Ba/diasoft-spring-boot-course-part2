package ru.diasoft.book_library.shell;

import java.util.stream.Collectors;

import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;

import ru.diasoft.book_library.model.Author;
import ru.diasoft.book_library.service.AuthorService;

@ShellComponent
public class AuthorCommands {

    private final AuthorService authorService;

    public AuthorCommands(AuthorService authorService) {
        this.authorService = authorService;
    }

    @ShellMethod(key = "author-list", value = "Показать всех авторов")
    public String listAuthors() {
        var authors = authorService.findAll();
        if (authors.isEmpty()) {
            return "Авторов нет";
        }
        return authors.stream()
                .map(a -> String.format("%d: %s", a.getId(), a.getName()))
                .collect(Collectors.joining("\n"));
    }

    @ShellMethod(key = "author-get", value = "Автор по id")
    public String getAuthor(long id) {
        return authorService.findById(id)
                .map(a -> String.format("%d: %s", a.getId(), a.getName()))
                .orElse("Автор не найден");
    }

    @ShellMethod(key = "author-add", value = "Добавить автора")
    public String addAuthor(String name) {
        Author author = authorService.create(name);
        return "Автор добавлен, id=" + author.getId();
    }
}
