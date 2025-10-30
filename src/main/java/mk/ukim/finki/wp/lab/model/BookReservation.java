package mk.ukim.finki.wp.lab.model;

public class BookReservation {
    String bookTitle;
    String readerName;
    String readerAddress;
    long numberOfCopies;

    public BookReservation(String bookTitle, String readerName, String readerAddress, long numberOfCopies) {
        this.bookTitle = bookTitle;
        this.readerName = readerName;
        this.readerAddress = readerAddress;
        this.numberOfCopies = numberOfCopies;
    }
}
