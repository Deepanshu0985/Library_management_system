package user;

import Books.Book;
import services.Library;
import services.booksearch;

import java.util.*;

public class Admin extends User implements adminfunctionality  {
    private static final Map<String, User> users = new HashMap<>();
    private final Library library;
    private final booksearch searchService;

    public Admin(int id, String name, String email, String role,
                 Library library, booksearch searchService) {
        super(id, name, email, role);
        this.library = library;
        this.searchService = searchService;
    }

    @Override
    public void AddBook(Book book) {
        library.addBook(book);
    }

    @Override
    public void RemoveBook(Book book) {
        library.removeBook(book);
    }

    public void UpdateBook(String isbn, String title, String author) {
        library.updateBook(isbn, title, author);
    }

    // 🔍 search delegations
    public Book findBookByIsbn(String isbn) {
        return searchService.searchByIsbn(isbn);
    }

    public List<Book> findBooksByTitle(String title) {
        return searchService.searchByTitle(title);
    }

    public List<Book> findBooksByAuthor(String author) {
        return searchService.searchByAuthor(author);
    }

    // patron logic unchanged...
    public void addpatron(User user) {
        String key = user.getEmail().toLowerCase();
        if (users.containsKey(key)) {
            System.out.println("Patron already exists: " + user.getName());
            return;
        }
        users.put(key, user);
        System.out.println("Patron added by Admin: " + user.getName());
    }

    public void removepatron(User user) {
        String key = user.getEmail().toLowerCase();
        if (users.remove(key) != null) {
            System.out.println(" Patron removed by Admin: " + user.getName());
        } else {
            System.out.println(" Patron not found: " + user.getName());
        }
    }

    public void displaypatrons() {
        System.out.println(" List of Patrons:");
        if (users.isEmpty()) {
            System.out.println("No patrons registered yet.");
            return;
        }
        for (User u : users.values()) {
            System.out.println(u.getId() + " - " + u.getName() + " (" + u.getEmail() + ")");
        }
    }

    @Override
    public String getRole() {
        return this.role;
    }
}
