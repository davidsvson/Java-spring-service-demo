package com.example.service_demo.repository;

import com.example.service_demo.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository {

    private List<Book> books = new ArrayList<>();
    private Long idCounter = 1L;


    public BookRepository() {
        books.add(new Book(idCounter++, "Java", "Susan"));
        books.add(new Book(idCounter++, "Java 2", "Laura"));
    }

    public List<Book> findAll() {
        return books;
    }

    public Book save(Book book) {
        book.setId(idCounter++);
        books.add(book);
        return book;
    }
}
