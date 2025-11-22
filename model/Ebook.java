package model;

public class Ebook extends Book{
    public Ebook(String id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public String getType() {
        return "dianzishu";
    }
}
