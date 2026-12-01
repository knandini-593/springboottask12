
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/books")
public class BookController {
    List<Book> books = new ArrayList<>();

    public BookController() {
        books.add(new Book(1, "Java Basics", "James", 450));
        books.add(new Book(2, "Python Guide", "John", 500));
        books.add(new Book(3, "Spring Boot", "James", 600));
    }

    // Display all books
    @GetMapping
    public List<Book> getAllBooks() {
        return books;
    }

    // Search book by ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    // Search book by author
    @GetMapping("/search")
    public List<Book> searchByAuthor(@RequestParam String author) {
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author))
                result.add(b);
        }
        return result;
    }

    // Add new book
    @PostMapping
    public String addBook(@RequestBody Book book) {
        books.add(book);
        return "Book added successfully";
    }

    // Update book details
    @PutMapping("/{id}")
    public String updateBook(@PathVariable int id, @RequestBody Book newBook) {
        for (Book b : books) {
            if (b.getId() == id) {
                b.setTitle(newBook.getTitle());
                b.setAuthor(newBook.getAuthor());
                b.setPrice(newBook.getPrice());
                return "Book updated successfully";
            }
        }
        return "Book not found";
    }

    // Delete book
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        boolean removed = books.removeIf(b -> b.getId() == id);
        return removed ? "Book deleted successfully" : "Book not found";
    }
}
