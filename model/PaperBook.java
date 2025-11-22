package model;

public class PaperBook extends Book{
    public PaperBook(String id, String title, String author) {
        super(id ,title, author);
    }

    @Override
    public String getType() {
        return "zhizhishu";
    }
}
