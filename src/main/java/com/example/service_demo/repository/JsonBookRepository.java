package com.example.service_demo.repository;

import com.example.service_demo.model.Book;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Repository
//@Primary
@Profile("prod") // det finns två Olika Bookrepository -> vilket ska användas?
// @Primary prioriters eller som i detta fall (@Profile) två olika profiler som sätts i
// applikation.properties
public class JsonBookRepository implements BookRepository {
    private final String FILE_PATH = "books.json";
    private final ObjectMapper objectMapper = new ObjectMapper();

    public JsonBookRepository() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            try {
                objectMapper.writeValue(file, new ArrayList<Book>());
            } catch (Exception e) {
                System.out.println("Fel skapa fil");
            }
        }
    }

    private List<Book> readFromFile() {
        try {
            File file = new File(FILE_PATH);
            return objectMapper.readValue(file, new TypeReference<List<Book>>() {});
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    private void writeToFile(List<Book> books) {
        try {
            objectMapper.writeValue(new File(FILE_PATH), books);
        } catch (Exception e){
            System.out.println("Error writing file");
        }
    }

    @Override
    public List<Book> findAll() {
        return readFromFile();
    }

    @Override
    public Book save(Book book) {
        List<Book> books = readFromFile();

        Long id = System.currentTimeMillis();
        book.setId(id);
        books.add(book);

        writeToFile(books);
        return book;
    }
}
