package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Author;

import java.util.List;

public class AuthorRepository {

    // Returns all authors from the in-memory DataHolder
    public List<Author> findAll() {
        return DataHolder.authors;
    }
}
