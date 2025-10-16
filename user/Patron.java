package user;

import Books.Book;
import services.Bookservice;
import java.util.*;

public class Patron extends User implements Borrower {
    private final List<Book> Borrow = new ArrayList<>();
    private final Bookservice library;

    public Patron(int id, String name, String email, String role, Bookservice library) {
        super(id, name, email, role);
        this.library = library;
    }

    @Override
    public void borrowBook(Book book) {
        if (book == null) {
            System.out.println("Cannot borrow a null book.");
            return;
        }
        Borrow.add(book);
        System.out.println(" Book borrowed by Patron: " + this.name + " → " + book.getTitle());
    }

    public void returnBook(Book book) {
        if (book == null) {
            System.out.println(" Cannot return a null book.");
            return;
        }
        if (Borrow.remove(book)) {
            library.returnBook(book);
            System.out.println( this.name + " returned: " + book.getTitle());
        } else {
            System.out.println( this.name + " did not borrow: " + book.getTitle());
        }
    }

    public void history() {
        System.out.println("Books borrowed by Patron: " + this.name);
        if (Borrow.isEmpty()) {
            System.out.println("— none —");
            return;
        }
        for (Book b : Borrow) {
            System.out.println("- " + b.getTitle() + " by " + b.getAuthor());
        }
    }

    @Override
    public String getRole() {
        return this.role;
    }
}
