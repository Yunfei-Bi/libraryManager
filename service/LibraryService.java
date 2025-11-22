package service;

import model.Book;
import exception.BookNotFoundException;

public interface LibraryService {
    void addBook(Book Book);
    Book findBookById(String id) throws BookNotFoundException;
    void removeBook(String id) throws BookNotFoundException;
    void listBooks();
}
