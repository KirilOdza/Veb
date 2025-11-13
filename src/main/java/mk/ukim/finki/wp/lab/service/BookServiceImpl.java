package mk.ukim.finki.wp.lab.service;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.service.BookService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {


    public List<Book> findAll() {
        return DataHolder.books;
    }


    public List<Book> listAll() {
        return List.of();
    }


    public List<Book> searchBooks(String text, Double rating) {
        return List.of();
    }

    @Override
    public void saveBook(String title, String genre, Double averageRating, Long authorId) {
        Optional<Author> author = DataHolder.authors.stream()
                .filter(a -> a.getId().equals(authorId))
                .findFirst();
        author.ifPresent(a -> DataHolder.books.add(new Book(title, genre, averageRating, System.currentTimeMillis(), a)));
    }

    @Override
    public void editBook(Long bookId, String title, String genre, Double averageRating, Long authorId) {
        Optional<Book> book = DataHolder.books.stream()
                .filter(b -> b.getId()==bookId)
                .findFirst();
        Optional<Author> author = DataHolder.authors.stream()
                .filter(a -> a.getId().equals(authorId))
                .findFirst();

        if (book.isPresent() && author.isPresent()) {
            book.get().setTitle(title);
            book.get().setGenre(genre);
            book.get().setAverageRating(averageRating);
            book.get().setAuthor(author.get());
        }
    }

    @Override
    public void deleteBook(Long bookId) {
        DataHolder.books.removeIf(b -> b.getId()==bookId);
    }
}
