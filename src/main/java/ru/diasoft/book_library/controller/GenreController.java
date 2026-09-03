package ru.diasoft.book_library.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;
import ru.diasoft.book_library.dto.GenreDto;
import ru.diasoft.book_library.dto.GenreRequest;
import ru.diasoft.book_library.model.Genre;
import ru.diasoft.book_library.service.GenreService;

@RestController
@RequestMapping("/api/genres")
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping
    public List<GenreDto> findAll() {
        return genreService.findAll().stream()
                .map(GenreDto::from)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<GenreDto> findById(@PathVariable Long id) {
        return genreService.findById(id)
                .map(GenreDto::from)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<GenreDto> create(@Valid @RequestBody GenreRequest request) {
        Genre genre = genreService.create(request.name());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(genre.getId())
                .toUri();
        return ResponseEntity.created(location).body(GenreDto.from(genre));
    }
}
