package Inventory;

import Books.Book;
import java.util.List;
import static Inventory.Savebook.authorIndex;

import static Inventory.Savebook.*;

public class Delete {
    public static void deleteBook(Book book) {
        isbnIndex.remove(book.getIsbn());
        List<Book> titleList = getTitleIndex().get(book.getTitle());
        if (titleList != null) {
            titleList.remove(book);
            if (titleList.isEmpty()) {
                titleIndex.remove(book.getTitle());
            }
        }
        List<Book> authorList = authorIndex.get(book.getAuthor());
        if (authorList != null) {
            authorList.remove(book);
            if (authorList.isEmpty()) {
                authorIndex.remove(book.getAuthor());
            }
        }
        System.out.println("Book deleted: " + book.getTitle());




    }

}
