package com.library.controller;

import com.library.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class LibraryController {

    // In-memory book list for POST demo
    private List<Book> bookList = new ArrayList<>();

    // -------------------------------------------------------
    // Task 2: GET /welcome - Returns a welcome message
    // -------------------------------------------------------
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System!";
    }

    // -------------------------------------------------------
    // Task 3: GET /count - Returns total number of books (int)
    // -------------------------------------------------------
    @GetMapping("/count")
    public int getTotalBooks() {
        return 250;
    }

    // -------------------------------------------------------
    // Task 4: GET /price - Returns a sample book price (double)
    // -------------------------------------------------------
    @GetMapping("/price")
    public double getSamplePrice() {
        return 349.99;
    }

    // -------------------------------------------------------
    // Task 5: GET /books - Returns list of book titles
    // -------------------------------------------------------
    @GetMapping("/books")
    public List<String> getAllBooks() {
        return Arrays.asList(
            "Clean Code",
            "The Pragmatic Programmer",
            "Design Patterns",
            "Effective Java",
            "Spring in Action"
        );
    }

    // -------------------------------------------------------
    // Task 6: GET /books/{id} - Returns book details by ID
    // -------------------------------------------------------
    @GetMapping("/books/{id}")
    public Book getBookById(@PathVariable int id) {
        List<Book> sampleBooks = Arrays.asList(
            new Book(1, "Clean Code", "Robert C. Martin", 499.00),
            new Book(2, "The Pragmatic Programmer", "Andrew Hunt", 599.00),
            new Book(3, "Design Patterns", "Gang of Four", 699.00),
            new Book(4, "Effective Java", "Joshua Bloch", 449.00),
            new Book(5, "Spring in Action", "Craig Walls", 549.00)
        );

        return sampleBooks.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(new Book(0, "Not Found", "N/A", 0.0));
    }

    // -------------------------------------------------------
    // Task 7: GET /search?title=... - Search by request param
    // -------------------------------------------------------
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Search result for title: \"" + title + "\" - Book found in the library catalog!";
    }

    // -------------------------------------------------------
    // Task 8: GET /author/{name} - Returns message with author name
    // -------------------------------------------------------
    @GetMapping("/author/{name}")
    public String getByAuthor(@PathVariable String name) {
        return "Showing all books written by author: " + name;
    }

    // -------------------------------------------------------
    // Task 9: POST /addbook - Accepts Book JSON, adds to list
    // -------------------------------------------------------
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully: " + book.getTitle();
    }

    // -------------------------------------------------------
    // Task 10: GET /viewbooks - Returns all added Book objects
    // -------------------------------------------------------
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        if (bookList.isEmpty()) {
            return Arrays.asList(
                new Book(101, "Sample Book", "Sample Author", 299.0)
            );
        }
        return bookList;
    }
}
