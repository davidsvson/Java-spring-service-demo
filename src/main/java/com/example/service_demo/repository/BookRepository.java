package com.example.service_demo.repository;

import com.example.service_demo.model.Book;

import java.util.List;

//interface så att det enkelt går att byta ut repository
// utan att behöva ändra något i service
public interface BookRepository {
    List<Book> findAll();
    Book save(Book book);
}
