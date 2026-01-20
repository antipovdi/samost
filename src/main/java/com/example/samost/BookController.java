package com.example.samost;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookRep bookRep;

    public BookController(BookRep bookRep) {
        this.bookRep = bookRep;
    }

    @GetMapping
    public ResponseEntity<List<Book>> getBooks() {
        return ResponseEntity.ok(bookRep.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> bookById(@PathVariable("id") Long id) {
        Optional<Book> clubData = bookRep.findById(id);
        if (clubData.isPresent()) {
            return ResponseEntity.ok(clubData.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookRep.save(book));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updBook(@PathVariable("id") Long id, @RequestBody Book book) {
        Optional<Book> clubData = bookRep.findById(id);
        if (clubData.isPresent()) {
            Book _book = clubData.get();
            _book.setTitle(book.getTitle());
            _book.setAuthor(book.getAuthor());
            return ResponseEntity.ok(bookRep.save(_book));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable("id") Long id) {
        bookRep.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<Book> getBookByPT(@RequestParam String title){
        List<Book> bookData = bookRep.findByTitleContaining(title);
        return bookData;
    }
}
