package com.klu;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class LibraryController {

    List<Book> books = new ArrayList<>();

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Library";
    }

    @GetMapping("/count")
    public int count() {
        return 50;
    }

    @GetMapping("/price")
    public double price() {
        return 450.50;
    }

    @GetMapping("/books")
    public List<String> books() {
        return Arrays.asList("Java","Python","Spring","React");
    }

    @GetMapping("/books/{id}")
    public String getBook(@PathVariable int id) {
        return "Book ID : " + id;
    }

    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching book : " + title;
    }

    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Author : " + name;
    }

    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        books.add(book);
        return "Book added successfully";
    }

    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return books;
    }

}