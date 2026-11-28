
package com.archivalia.book;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookRepository repo;

    public BookController(BookRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Book> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> one(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<Book> search(@RequestParam String query) {
        return repo.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
                query, query);
    }

    @PostMapping
    public Book add(@RequestBody Book b) {
        return repo.save(b);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody Book updatedBook) {

        return repo.findById(id).map(b -> {
            b.title = updatedBook.title;
            b.author = updatedBook.author;
            b.category = updatedBook.category;
            b.availableCopies = updatedBook.availableCopies;

            return ResponseEntity.ok(repo.save(b));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repo.deleteById(id);

        return ResponseEntity.ok(
                Map.of("message", "Book deleted successfully",
                       "id", id));
    }

    @PostMapping("/{id}/checkout")
    public ResponseEntity<?> checkout(@PathVariable Long id) {

        return repo.findById(id).map(b -> {

            if (b.availableCopies <= 0) {
                return ResponseEntity.status(409)
                        .body(Map.of("error", "No copies available"));
            }

            b.availableCopies--;
            repo.save(b);

            return ResponseEntity.ok(b);

        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/return")
    public ResponseEntity<?> giveBack(@PathVariable Long id) {

        return repo.findById(id).map(b -> {

            b.availableCopies++;
            repo.save(b);

            return ResponseEntity.ok(b);

        }).orElse(ResponseEntity.notFound().build());
    }
}
