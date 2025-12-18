package mk.ukim.finki.wp.lab.web;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.service.BookService;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.web.IWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;
import java.util.List;

public class BookListServlet extends HttpServlet {
    private final BookService bookService;
    private final SpringTemplateEngine springTemplateEngine;

    public BookListServlet(BookService bookService, SpringTemplateEngine springTemplateEngine) {
        this.bookService = bookService;
        this.springTemplateEngine = springTemplateEngine;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {


        String searchText = req.getParameter("searchText");
        String minRatingParam = req.getParameter("minRating");

        double minRating = 0;
        if (minRatingParam != null && !minRatingParam.isEmpty()) {
            try {
                minRating = Double.parseDouble(minRatingParam);
            } catch (NumberFormatException ignore) {}
        }


        List<Book> books;
        if ((searchText != null && !searchText.isEmpty()) || minRating > 0) {
            books = bookService.searchBooks(searchText, minRating);
        } else {
            books = bookService.listAll();
        }


        IWebExchange webExchange = JakartaServletWebApplication
                .buildApplication(req.getServletContext())
                .buildExchange(req, resp);

        WebContext context = new WebContext(webExchange);

        context.setVariable("books", books);


        springTemplateEngine.process("listBooks.html", context, resp.getWriter());
    }
}
