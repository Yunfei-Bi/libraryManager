package factory;

import model.Book;

// 用户输入 "Ebook" 或 "PaperBook"，工厂用 Class.forName() 创建对象。
public class BookFactory {
    public static Book createBook(String className, String id, String title, String author) 
    throws Exception {
        Class<?> clazz = Class.forName("model." + className);

        // 使用反射调用构造函数
        return (Book) clazz
        .getConstructor(String.class, String.class, String.class)
        .newInstance(id, title, author);
    }
}