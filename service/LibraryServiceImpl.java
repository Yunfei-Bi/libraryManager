package service;

import model.Book;
import exception.BookNotFoundException;

import java.util.concurrent.*;
import java.util.*;

public class LibraryServiceImpl implements LibraryService {
    
    private final Map<String, Book> books = new ConcurrentHashMap<>();

    private final ExecutorService executor = Executors.newFixedThreadPool(4);

    private LibraryServiceImpl() {} // 私有构造器

    // Holder 内部类：延迟初始化，线程安全
    private static class Holder {
        private static final LibraryServiceImpl INSTANCE = new LibraryServiceImpl();
    }

    public static LibraryServiceImpl getInstance() {
        return Holder.INSTANCE;
    }

    @Override
    public void addBook(Book book) {
        executor.submit(() -> {
            books.put(book.getId(), book);
            System.out.println("[线程]添加图书: " + book);
        });
    }

    @Override
    public Book findBookById(String id) throws BookNotFoundException {
        Book b = books.get(id);
        if (b == null) throw new BookNotFoundException("未找到图书 id = " + id);
        return b;
    }

    @Override
    public void removeBook(String id) throws BookNotFoundException {
        executor.submit(() -> {
            if (!books.containsKey(id)) {
                System.out.println("[线程]删除失败，图书不存在");
            } else {
                books.remove(id);
                System.out.println("[线程]删除图书 id = " + id);
            }
        });
    }

    @Override
    public void listBooks() {
        executor.submit(() -> {
            books.values().forEach(System.out::println);
        });
    }

}