package services;
import Books.Book;
import java.util.List;

public interface Search {
    Book searchByIsbn(String isbn);
    List<Book> searchByTitle(String title);
    List<Book> searchByAuthor(String author);
}
