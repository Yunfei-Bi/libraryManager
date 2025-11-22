package model;

public abstract class Book {
    protected String id;
    protected String title;
    protected String author;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public abstract String getType();  // 用于多态展示

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " - " + author + " (" + getType() + ")";
    }
}
