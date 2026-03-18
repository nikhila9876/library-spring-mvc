package com.library.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.library.model.Book;

@RestController
public class LibraryController {

    List<Book> books = new ArrayList<>();

    // 1. Welcome
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }

    // 2. Count
    @GetMapping("/count")
    public int count() {
        return 100;
    }

    // 3. Price
    @GetMapping("/price")
    public double price() {
        return 499.99;
    }

    // 4. List of books
    @GetMapping("/books")
    public List<String> getBooks() {
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Spring");
        list.add("Python");
        return list;
    }

    // 5. PathVariable
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Book details for ID: " + id;
    }

    // 6. RequestParam
    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching for book: " + title;
    }

    // 7. Author
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Books by author: " + name;
    }

    // 8. Add Book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        books.add(book);
        return "Book added successfully";
    }

    // 9. View Books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return books;
    }
}