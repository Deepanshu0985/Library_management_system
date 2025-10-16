package services;

import Books.Book;
import java.util.*;
import static Inventory.Savebook.*;

public class Update implements UpdateService {

    @Override
    public void updateTitle(String isbn, String newTitle) {
        Book book = getIsbnIndex().get(isbn);

        if (book == null) {
            System.out.println(" No book found with ISBN: " + isbn);
            return;
        }

        // Remove from old title index
        List<Book> oldTitleList = getTitleIndex().get(book.getTitle());
        if (oldTitleList != null) {
            oldTitleList.remove(book);
            if (oldTitleList.isEmpty()) {
                getTitleIndex().remove(book.getTitle());
            }
        }

        // Create new Book with updated title
        Book updatedBook = new Book(book.getIsbn(), newTitle, book.getAuthor());

        // Update indexes
        getIsbnIndex().put(isbn, updatedBook);
        getTitleIndex().computeIfAbsent(newTitle, k -> new ArrayList<>()).add(updatedBook);

        // Update author list
        List<Book> authorList = getAuthorIndex().get(book.getAuthor());
        if (authorList != null) {
            authorList.remove(book);
            authorList.add(updatedBook);
        }

        System.out.println("Title updated for ISBN " + isbn + " → " + newTitle);
    }

    @Override
    public void updateAuthor(String isbn, String newAuthor) {
        Book book = getIsbnIndex().get(isbn);

        if (book == null) {
            System.out.println("No book found with ISBN: " + isbn);
            return;
        }

        // Remove from old author index
        List<Book> oldAuthorList = getAuthorIndex().get(book.getAuthor());
        if (oldAuthorList != null) {
            oldAuthorList.remove(book);
            if (oldAuthorList.isEmpty()) {
                getAuthorIndex().remove(book.getAuthor());
            }
        }

        // Create new Book with updated author
        Book updatedBook = new Book(book.getIsbn(), book.getTitle(), newAuthor);

        // Update indexes
        getIsbnIndex().put(isbn, updatedBook);
        List<Book> titleList = getTitleIndex().get(book.getTitle());
        if (titleList != null) {
            titleList.remove(book);
            titleList.add(updatedBook);
        }

        getAuthorIndex().computeIfAbsent(newAuthor, k -> new ArrayList<>()).add(updatedBook);
        System.out.println(" Author updated for ISBN " + isbn + " → " + newAuthor);
    }

    @Override
    public void updateBook(String isbn, String newTitle, String newAuthor) {
        updateTitle(isbn, newTitle);
        updateAuthor(isbn, newAuthor);
    }
}
