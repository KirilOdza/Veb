package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.repository.AuthorRepository;
import mk.ukim.finki.wp.lab.repository.BookRepository;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public DataSeeder(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @PostConstruct
    public void init() {

        Author rowling = authorRepository.save(new Author("J.K.", "Rowling"));
        Author orwell = authorRepository.save(new Author("George", "Orwell"));
        Author fitz = authorRepository.save(new Author("F. Scott", "Fitzgerald"));
        Author austen = authorRepository.save(new Author("Jane", "Austen"));

        bookRepository.save(new Book("Harry Potter and the Philosopher's Stone", "Fantasy", 4.8, rowling));
        bookRepository.save(new Book("Harry Potter and the Chamber of Secrets", "Fantasy", 4.7, rowling));
        bookRepository.save(new Book("1984", "Dystopian", 4.9, orwell));
        bookRepository.save(new Book("Animal Farm", "Satire", 4.6, orwell));
        bookRepository.save(new Book("The Great Gatsby", "Classic", 4.5, fitz));
        bookRepository.save(new Book("Pride and Prejudice", "Romance", 4.7, austen));
        bookRepository.save(new Book("Emma", "Romance", 4.4, austen));
    }
}
