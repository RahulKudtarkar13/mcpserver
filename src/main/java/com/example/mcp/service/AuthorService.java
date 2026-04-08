package com.example.mcp.service;


import com.example.mcp.model.Author;
import com.example.mcp.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    private final List<Author> authors = new ArrayList<>();

    public AuthorService() {
        // Dummy Data
        authors.add(new Author(
                1L,
                "J.K. Rowling",
                Arrays.asList(
                        new Book(101L, "Harry Potter 1", 500),
                        new Book(102L, "Harry Potter 2", 600)
                )
        ));

        authors.add(new Author(
                2L,
                "George R.R. Martin",
                Arrays.asList(
                        new Book(201L, "Game of Thrones", 800),
                        new Book(202L, "Clash of Kings", 750)
                )
        ));
    }

    public List<Author> getAllAuthors() {
        return authors;
    }

    public Optional<Author> getAuthorById(Long id) {
        return authors.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst();
    }

    public Author addAuthor(Author author) {
        authors.add(author);
        return author;
    }
}
