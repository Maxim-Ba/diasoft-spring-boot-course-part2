package ru.diasoft.book_library.shell;

import java.util.stream.Collectors;

import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;

import ru.diasoft.book_library.dao.AuthorDao;
import ru.diasoft.book_library.model.Author;

@ShellComponent
public class AuthorCommands {

    private final AuthorDao authorDao;

    public AuthorCommands(AuthorDao authorDao) {
        this.authorDao = authorDao;
    }

    @ShellMethod(key = "author-list", value = "Показать всех авторов")
    public String listAuthors() {
        var authors = authorDao.findAll();
        if (authors.isEmpty()) {
            return "Авторов нет";
        }
        return authors.stream()
                .map(a -> String.format("%d: %s", a.getId(), a.getName()))
                .collect(Collectors.joining("\n"));
    }

    @ShellMethod(key = "author-get", value = "Автор по id")
    public String getAuthor(long id) {
        return authorDao.findById(id)
                .map(a -> String.format("%d: %s", a.getId(), a.getName()))
                .orElse("Автор не найден");
    }

    @ShellMethod(key = "author-add", value = "Добавить автора")
    public String addAuthor(String name) {
        Author author = new Author();
        author.setName(name);
        Long id = authorDao.insert(author);
        return "Автор добавлен, id=" + id;
    }
}
