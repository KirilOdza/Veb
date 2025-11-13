package mk.ukim.finki.wp.lab.model;

import lombok.Getter;

@Getter
public class Book {
    String title;
    String genre;
    double averageRating;
    private long id;
    private Author author;
    public Book(String title, String genre, double averageRating,long id,Author author) {
        this.title = title;
        this.genre = genre;
        this.averageRating = averageRating;
        this.id = id;
        this.author = author;
    }


    public void setAuthor(Author author) {
        this.author = author;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setAverageRating(double averageRating) {
        this.averageRating = averageRating;
    }

    public void setId(long id) {
        this.id = id;
    }
}
