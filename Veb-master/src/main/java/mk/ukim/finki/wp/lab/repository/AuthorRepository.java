package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Author;

import java.util.List;

public class AuthorRepository {

    public List<Author> findAll() {
        return DataHolder.authors;
    }

    public Author save(Author rowling) {
        return null;
    }
}
