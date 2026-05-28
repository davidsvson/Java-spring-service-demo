package com.example.service_demo.repository;

import com.example.service_demo.model.Book;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@Profile("dev")
//@Primary
public class ArrayBookRepository implements BookRepository{

    private List<Book> books = new ArrayList<>();
    private Long idCounter = 1L;


    public ArrayBookRepository() {
        books.add(new Book(idCounter++, "Java", "Susan"));
        books.add(new Book(idCounter++, "Java 2", "Laura"));
    }

    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public Book save(Book book) {
        book.setId(idCounter++);
        books.add(book);
        return book;
    }
}
