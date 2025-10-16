package Inventory;

import Books.Book;
import java.util.*;

import static Inventory.Savebook.*;

public class Find {

    // Constructor injection — gives Find access to SaveBook’s maps

    public static void findbyIsbn(String isbn) {
        Book book = getIsbnIndex().get(isbn);
        if (book != null) {
            System.out.println("Found by ISBN: " + book);
        } else {
            System.out.println("No book found with ISBN: " + isbn);
        }
    }

    public static void findbytitle(String title) {
        List<Book> books = getTitleIndex().get(title);
        if (books != null && !books.isEmpty()) {
            System.out.println("✅ Found by Title (" + title + "): " + books);
        } else {
            System.out.println("❌ No books found with title: " + title);
        }
    }

    public static void findbyauthor(String author) {
        List<Book> books = getAuthorIndex().get(author);
        if (books != null && !books.isEmpty()) {
            System.out.println("✅ Found by Author (" + author + "): " + books);
        } else {
            System.out.println("❌ No books found by author: " + author);
        }
    }
}
