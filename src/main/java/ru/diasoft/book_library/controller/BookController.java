package ru.diasoft.book_library.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;
import ru.diasoft.book_library.dto.BookDto;
import ru.diasoft.book_library.dto.BookRequest;
import ru.diasoft.book_library.dto.CommentDto;
import ru.diasoft.book_library.dto.CommentRequest;
import ru.diasoft.book_library.model.Book;
import ru.diasoft.book_library.model.Comment;
import ru.diasoft.book_library.service.BookService;
import ru.diasoft.book_library.service.CommentService;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;
    private final CommentService commentService;

    public BookController(BookService bookService, CommentService commentService) {
        this.bookService = bookService;
        this.commentService = commentService;
    }

    @GetMapping
    public List<BookDto> findAll() {
        return bookService.findAll().stream()
                .map(BookDto::from)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDto> findById(@PathVariable Long id) {
        return bookService.findById(id)
                .map(BookDto::from)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookDto> create(@Valid @RequestBody BookRequest request) {
        Book book = bookService.create(request.title(), request.authorId(), request.genreId());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(book.getId())
                .toUri();
        return ResponseEntity.created(location).body(BookDto.from(book));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookDto> update(@PathVariable Long id, @Valid @RequestBody BookRequest request) {
        boolean updated = bookService.update(id, request.title(), request.authorId(), request.genreId());
        if (!updated) {
            return ResponseEntity.notFound().build();
        }
        return bookService.findById(id)
                .map(BookDto::from)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!bookService.delete(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/comments")
    public ResponseEntity<List<CommentDto>> findComments(@PathVariable Long id) {
        if (bookService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        List<CommentDto> comments = commentService.findByBookId(id).stream()
                .map(CommentDto::from)
                .toList();
        return ResponseEntity.ok(comments);
    }

    @PostMapping("/{id}/comments")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CommentDto> addComment(@PathVariable Long id,
            @Valid @RequestBody CommentRequest request) {
        if (bookService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Comment comment = commentService.create(request.text(), id);
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/api/comments/{commentId}")
                .buildAndExpand(comment.getId())
                .toUri();
        return ResponseEntity.created(location).body(CommentDto.from(comment));
    }
}
