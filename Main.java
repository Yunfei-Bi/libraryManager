import factory.BookFactory;
import service.LibraryServiceImpl;
import model.Book;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        LibraryServiceImpl service = LibraryServiceImpl.getInstance();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 图书管理系统 ===");
            System.out.println("1. 添加图书");
            System.out.println("2. 查找图书");
            System.out.println("3. 删除图书");
            System.out.println("4. 列出所有图书");
            System.out.println("0. 退出");
            System.out.print("请选择: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("输入图书类型(Ebook/PaperBook): ");
                        String type = scanner.nextLine();

                        System.out.print("输入ID: ");
                        String id = scanner.nextLine();

                        System.out.print("输入书名: ");
                        String title = scanner.nextLine();

                        System.out.print("输入作者: ");
                        String author = scanner.nextLine();

                        // 工厂 + 反射
                        Book book = BookFactory.createBook(type, id, title, author);
                        service.addBook(book);
                        break;

                    case 2:
                        System.out.print("输入查找ID: ");
                        System.out.println(service.findBookById(scanner.nextLine()));
                        break;

                    case 3:
                        System.out.print("输入删除ID: ");
                        service.removeBook(scanner.nextLine());
                        break;

                    case 4:
                        service.listBooks();
                        break;

                    case 0:
                        System.out.println("退出系统");
                        System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("错误：" + e.getMessage());
            }
        }
    }
}
