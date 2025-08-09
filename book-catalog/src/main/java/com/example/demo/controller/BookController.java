package com.example.demo.controller;

import com.example.demo.model.Book;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class BookController {

    @GetMapping("/bookXYZ")
    @ResponseBody
    public List<Book> getBooks() {
        List<Book> bookList = new ArrayList<>();
        bookList.add(new Book("bookId-101", "Java Tutorials", "Krishna"));
        bookList.add(new Book("bookId-102", "Spring Tutorials", "Mahesh"));
        bookList.add(new Book("bookId-103", "Angular Tutorials", "Marah"));
        return bookList;
    }
}