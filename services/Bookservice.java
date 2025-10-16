package services;

import Books.Book;

public interface Bookservice {
    void addBook(Book book);
    void removeBook(Book book);
    void returnBook(Book book);
}
