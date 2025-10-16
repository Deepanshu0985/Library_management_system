package services;
import Books.Book;
import Inventory.Savebook;

import java.util.Collections;
import java.util.List;

public class booksearch implements Search {
    public Book searchByIsbn(String isbn) {
        if (isbn == null) return null;
        return Savebook.getIsbnIndex().get(isbn);
    }

    @Override
    public List<Book> searchByTitle(String title) {
        if (title == null) return Collections.emptyList();
        return Savebook.getTitleIndex()
                .getOrDefault(title, Collections.emptyList());
    }

    @Override
    public List<Book> searchByAuthor(String author) {
        if (author == null) return Collections.emptyList();
        return Savebook.getAuthorIndex()
                .getOrDefault(author, Collections.emptyList());
    }

}
