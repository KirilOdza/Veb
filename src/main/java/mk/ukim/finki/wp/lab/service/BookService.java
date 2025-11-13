package mk.ukim.finki.wp.lab.service;

import mk.ukim.finki.wp.lab.model.Book;
import java.util.List;

public interface BookService {
    List<Book> findAll();  // <- this method must exist
    void saveBook(String title, String genre, Double averageRating, Long authorId);
    void editBook(Long bookId, String title, String genre, Double averageRating, Long authorId);
    void deleteBook(Long bookId);

    List<Book> listAll();
}
