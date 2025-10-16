package services;

public interface UpdateService {
    void updateTitle(String isbn, String newTitle);
    void updateAuthor(String isbn, String newAuthor);
    void updateBook(String isbn, String newTitle, String newAuthor);
}
