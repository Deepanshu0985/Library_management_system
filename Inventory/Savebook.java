package Inventory;
import Books.Book;
import java.util.*;

public class Savebook{

        static final Map<String, Books.Book> isbnIndex = new HashMap<>();
        static final Map<String, List<Books.Book>> titleIndex = new HashMap<>();
        static final Map<String, List<Books.Book>> authorIndex = new HashMap<>();

        public static Map<String, Books.Book> getIsbnIndex() { return isbnIndex; }
        public static Map<String, List<Books.Book>> getTitleIndex() { return titleIndex; }
        public static Map<String, List<Books.Book>> getAuthorIndex() { return authorIndex; }

        public static void saveBook(Book book) {
        isbnIndex.put(book.getIsbn(), book);

//  Add to title
        if (titleIndex.containsKey(book.getTitle())) {
            List<Book> books = titleIndex.get(book.getTitle());
            books.add(book);
        } else {
            List<Book> newList = new ArrayList<>();
            newList.add(book);
            titleIndex.put(book.getTitle(), newList);
        }

//Add to author
        if (authorIndex.containsKey(book.getAuthor())) {
            List<Book> books = authorIndex.get(book.getAuthor());
            books.add(book);
        } else {
            List<Book> newList = new ArrayList<>();
            newList.add(book);
            authorIndex.put(book.getAuthor(), newList);
        }
        System.out.println("Book saved: " + book.getTitle());
    }

}
