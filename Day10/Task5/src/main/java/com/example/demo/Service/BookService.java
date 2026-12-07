
package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.BookDAO;
import com.example.demo.Model.BookEntity;

@Service
public class BookService {

    final BookDAO bd;

    BookService(BookDAO bd) {
        this.bd = bd;
    }

    public BookEntity addBook(BookEntity b) {

        return bd.addBook(b);
    }

    public List<BookEntity> getAllBooks() {

        return bd.getAllBooks();
    }

    public BookEntity getBookById(int id) {

        return bd.getBookById(id);
    }

    public String deleteBook(int id) {

        return bd.deleteBook(id);
    }

    public BookEntity updateBook(int id, BookEntity b) {

        return bd.updateBook(id, b);
    }

    public List<BookEntity> getBooksByAuthor(String authorName) {

        return bd.getBooksByAuthor(authorName);
    }

    public List<BookEntity> getBooksByCategory(String category) {

        return bd.getBooksByCategory(category);
    }

    public List<BookEntity> getAvailableBooks() {

        return bd.getAvailableBooks();
    }

    public List<BookEntity> getUnavailableBooks() {

        return bd.getUnavailableBooks();
    }
}