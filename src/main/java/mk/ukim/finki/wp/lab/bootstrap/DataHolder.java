package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.model.BookReservation;
import java.util.ArrayList;
import java.util.List;

public class DataHolder {
    public static List<Book> books = new ArrayList<>();
    public static List<BookReservation> reservations = new ArrayList<>();

    @PostConstruct
    public void init() {
        books.add( new Book("title1","genre1",3.98));
        books.add( new Book("title2","genre2",3.98));
        books.add( new Book("title3","genre3",3.98));
        books.add( new Book("title4","genre4",3.98));
        books.add( new Book("title5","genre5",3.98));
        books.add( new Book("title6","genre6",3.98));
        books.add( new Book("title7","genre7",3.98));
        books.add( new Book("title8","genre8",3.98));
        books.add( new Book("title9","genre9",3.98));
        books.add( new Book("title10","genre10",3.98));
    }
}
