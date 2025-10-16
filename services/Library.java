package services;

import Books.Book;
import java.util.*;
import static Inventory.Savebook.*;
import Inventory.Delete;

public class Library implements Bookservice, UpdateService {

    @Override
    public void addBook(Book book) {
        saveBook(book);
        System.out.println(" Book added to library: " + book.getTitle());
    }

    @Override
    public void removeBook(Book book) {
        Delete.deleteBook(book);
        System.out.println("Book removed from library: " + book.getTitle());
    }

    @Override
    public void updateTitle(String isbn, String newTitle) {
        Book book = getIsbnIndex().get(isbn);
        if (book == null) {
            System.out.println(" No book found with ISBN: " + isbn);
            return;
        }

        List<Book> oldTitleList = getTitleIndex().get(book.getTitle());
        if (oldTitleList != null) {
            oldTitleList.remove(book);
            if (oldTitleList.isEmpty()) getTitleIndex().remove(book.getTitle());
        }

        Book updated = new Book(book.getIsbn(), newTitle, book.getAuthor());
        getIsbnIndex().put(isbn, updated);
        getTitleIndex().computeIfAbsent(newTitle, k -> new ArrayList<>()).add(updated);

        List<Book> authorList = getAuthorIndex().get(book.getAuthor());
        if (authorList != null) { authorList.remove(book); authorList.add(updated); }

        System.out.println("Title updated for ISBN " + isbn + " → " + newTitle);
    }

    @Override
    public void updateAuthor(String isbn, String newAuthor) {
        Book book = getIsbnIndex().get(isbn);
        if (book == null) {
            System.out.println(" No book found with ISBN: " + isbn);
            return;
        }

        List<Book> oldAuthorList = getAuthorIndex().get(book.getAuthor());
        if (oldAuthorList != null) {
            oldAuthorList.remove(book);
            if (oldAuthorList.isEmpty()) getAuthorIndex().remove(book.getAuthor());
        }

        Book updated = new Book(book.getIsbn(), book.getTitle(), newAuthor);
        getIsbnIndex().put(isbn, updated);

        List<Book> titleList = getTitleIndex().get(book.getTitle());
        if (titleList != null) { titleList.remove(book); titleList.add(updated); }

        getAuthorIndex().computeIfAbsent(newAuthor, k -> new ArrayList<>()).add(updated);
        System.out.println("Author updated for ISBN " + isbn + " → " + newAuthor);
    }

    @Override
    public void updateBook(String isbn, String newTitle, String newAuthor) {
        updateTitle(isbn, newTitle);
        updateAuthor(isbn, newAuthor);
    }

    @Override
    public void returnBook(Book book) {
        if (book == null) {
            System.out.println(" Cannot return a null book.");
            return;
        }
        saveBook(book);
        System.out.println(" Book returned to library: " + book.getTitle());
    }
}
