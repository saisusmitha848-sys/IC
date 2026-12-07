
package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.BookEntity;
import com.example.demo.Service.BookService;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*")
public class BookController {

    final BookService bs;

    BookController(BookService bs) {
        this.bs = bs;
    }

    @PostMapping
    public BookEntity addBook(@RequestBody BookEntity b) {

        return bs.addBook(b);
    }

    @GetMapping
    public List<BookEntity> getAllBooks() {

        return bs.getAllBooks();
    }

    @GetMapping("/{id}")
    public BookEntity getBookById(@PathVariable int id) {

        return bs.getBookById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {

        return bs.deleteBook(id);
    }

    @PutMapping("/{id}")
    public BookEntity updateBook(@PathVariable int id, @RequestBody BookEntity b) {

        return bs.updateBook(id, b);
    }

    @GetMapping("/author/{authorName}")
    public List<BookEntity> getBooksByAuthor(@PathVariable String authorName) {

        return bs.getBooksByAuthor(authorName);
    }

    @GetMapping("/category/{category}")
    public List<BookEntity> getBooksByCategory(@PathVariable String category) {

        return bs.getBooksByCategory(category);
    }

    @GetMapping("/available")
    public List<BookEntity> getAvailableBooks() {

        return bs.getAvailableBooks();
    }

    @GetMapping("/unavailable")
    public List<BookEntity> getUnavailableBooks() {

        return bs.getUnavailableBooks();
    }
}