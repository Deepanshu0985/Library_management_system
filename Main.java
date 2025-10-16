import Books.Book;
import services.booksearch;
import user.Admin;
import user.Patron;
import services.Library;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome to Book Management System!");

        // one shared service instance
        Library library = new Library();
        booksearch search = new booksearch() ;

        // admins and patrons use the SAME library

        Admin admin  = new Admin(1, "Admin User",  "admin1@example.com", "Admin", library , search);
        Admin admin2 = new Admin(2, "Admin User2", "admin2@example.com", "Admin", library, search);

        Patron user1 = new Patron(101, "Patron User1", "p1@example.com", "Patron", library);
        Patron user2 = new Patron(102, "Patron User2", "p2@example.com", "Patron", library);

        // books
        Book b1 = new Book("1234567890", "Java Programming",   "John Doe");
        Book b2 = new Book("0987654321", "Python Programming", "Jane Smith");
        Book b3 = new Book("1122334455", "Java Programming",   "Alice Johnson");

        //  Admin: add books
        admin.AddBook(b1);
        admin.AddBook(b2);
        admin.AddBook(b3);

        // --- Admin: add patrons
        admin.addpatron(user1);
        admin.addpatron(user2);
        admin.displaypatrons();

        // admin2 sees the same patron list
        admin2.displaypatrons();

        // duplicate add should not be done
        admin2.addpatron(user1);

        //  Patron: borrow + history
        user1.borrowBook(b1);
        user1.borrowBook(b2);
        user1.history();

//        return book
        user1.returnBook(b1);
        user1.history();

        //  Admin: update book
        admin.UpdateBook("1234567890", "Advanced Java Programming", "John D.");
        admin.UpdateBook("0987654321", "Python 3 Mastery", "Jane A. Smith");

        // Admin: remove book
        admin.RemoveBook(b3);

        // --- Admin: show details
        admin2.showuser();
//        update email
        admin2.setEmail("new-admin2@example.com");
        admin2.showuser();

        // Admin: remove patron
        admin2.removepatron(user2);
        admin.displaypatrons();
        System.out.println("\n Search by ISBN:");
        Book found = admin.findBookByIsbn("1234567890");
        System.out.println(found != null ? " Found: " + found.getTitle() : "Not found");
        admin2.showuser();



    }
}
