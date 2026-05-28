package com.example.service_demo.service;

import com.example.service_demo.model.Book;
import com.example.service_demo.repository.ArrayBookRepository;
import com.example.service_demo.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book createBook(Book book) {

        return bookRepository.save(book);
    }

}
