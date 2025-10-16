package user;
import Books.Book;

public interface adminfunctionality {
    void AddBook(Book book);
    void RemoveBook(Book book);
    void addpatron(User user);
    void removepatron(User user);
    void displaypatrons();
}
