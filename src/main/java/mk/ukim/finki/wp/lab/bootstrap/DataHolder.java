package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.model.BookReservation;

import java.util.ArrayList;
import java.util.List;

public class DataHolder {

    public static List<Book> books = new ArrayList<>();
    public static List<Author> authors = new ArrayList<>();
    public static List<BookReservation> reservations = new ArrayList<>();

    @PostConstruct
    public void init() {

        authors.add(new Author(1L, "J.K.", "Rowling", "UK", "Author of Harry Potter series"));
        authors.add(new Author(2L, "George", "Orwell", "UK", "Author of 1984 and Animal Farm"));
        authors.add(new Author(3L, "F. Scott", "Fitzgerald", "USA", "Author of The Great Gatsby"));
        authors.add(new Author(4L, "Jane", "Austen", "UK", "Famous for Pride and Prejudice"));

        books.add(new Book("Harry Potter and the Philosopher's Stone", "Fantasy", 4.8, 123123131, authors.get(0)));
        books.add(new Book("Harry Potter and the Chamber of Secrets", "Fantasy", 4.7, 321313131, authors.get(0)));
        books.add(new Book("1984", "Dystopian", 4.9, 321321313, authors.get(1)));
        books.add(new Book("Animal Farm", "Satire", 4.6, 31231231, authors.get(1)));
        books.add(new Book("The Great Gatsby", "Classic", 4.5, 312312313, authors.get(2)));
        books.add(new Book("Pride and Prejudice", "Romance", 4.7, 31231321, authors.get(3)));
        books.add(new Book("Emma", "Romance", 4.4, 3213123, authors.get(3)));
        books.add(new Book("Sense and Sensibility", "Romance", 4.3, 231, authors.get(3)));
        books.add(new Book("Harry Potter and the Prisoner of Azkaban", "Fantasy", 4.8, 31231, authors.get(0)));
        books.add(new Book("Harry Potter and the Goblet of Fire", "Fantasy", 4.9, 87897, authors.get(0)));

    }
}
