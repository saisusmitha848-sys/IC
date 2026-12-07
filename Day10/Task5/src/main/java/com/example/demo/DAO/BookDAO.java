package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.demo.Model.BookEntity;
import com.example.demo.Repository.BookRepository;

@Repository
public class BookDAO {

    private final BookRepository bookRepository;

    public BookDAO(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<BookEntity> getBooksByAuthor(String authorName) {
        return bookRepository.findByAuthorName(authorName);
    }

    public BookEntity addBook(BookEntity b) {
        return bookRepository.save(b);
    }

    public List<BookEntity> getAllBooks() {
        return bookRepository.findAll();
    }

    public BookEntity getBookById(int id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + id));
    }

    public String deleteBook(int id) {
        if (!bookRepository.existsById(id)) {
            throw new IllegalArgumentException("Book not found: " + id);
        }
        bookRepository.deleteById(id);
        return "Book deleted successfully";
    }

    public BookEntity updateBook(int id, BookEntity b) {
        BookEntity existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + id));
        existingBook.setBookTitle(b.getBookTitle());
        existingBook.setAuthorName(b.getAuthorName());
        existingBook.setCategory(b.getCategory());
        existingBook.setPublisher(b.getPublisher());
        existingBook.setPrice(b.getPrice());
        existingBook.setTotalCopies(b.getTotalCopies());
        existingBook.setAvailableCopies(b.getAvailableCopies());
        return bookRepository.save(existingBook);
    }

    public List<BookEntity> getBooksByCategory(String category) {
        return bookRepository.findByCategory(category);
    }

    public List<BookEntity> getAvailableBooks() {
        return bookRepository.findByAvailableCopiesGreaterThan(0);
    }

    public List<BookEntity> getUnavailableBooks() {
        return bookRepository.findByAvailableCopiesEquals(0);
    }

}
