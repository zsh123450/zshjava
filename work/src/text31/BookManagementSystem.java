package text31;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class BookManagementSystem {
    private ArrayList<Book> books; // 存储图书的集合
    private static final String FILE_PATH = "books.dat"; // 持久化文件路径

    public BookManagementSystem() {
        books = new ArrayList<>();
        loadBooksFromFile(); // 初始化时从文件加载数据
    }

    // 添加图书
    public void addBook(Book book) {
        if (!books.contains(book)) {
            books.add(book);
            saveBooksToFile(); // 保存到文件
            System.out.println("图书添加成功！");
        } else {
            System.out.println("该ISBN的图书已存在！");
        }
    }

    // 查看所有图书（按ISBN升序）
    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("暂无图书信息！");
            return;
        }
        // 按ISBN升序排序
        Collections.sort(books, Comparator.comparing(Book::getIsbn));
        System.out.println("\n===== 图书列表 =====");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    // 借书操作
    public void borrowBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                if (book.borrowBook()) {
                    saveBooksToFile();
                    System.out.println("借书成功！当前库存：" + book.getStock());
                } else {
                    System.out.println("库存不足，借书失败！");
                }
                return;
            }
        }
        System.out.println("未找到该ISBN的图书！");
    }

    // 还书操作
    public void returnBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                book.returnBook();
                saveBooksToFile();
                System.out.println("还书成功！当前库存：" + book.getStock());
                return;
            }
        }
        System.out.println("未找到该ISBN的图书！");
    }

    // 将图书信息保存到文件（序列化）
    private void saveBooksToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(books);
        } catch (IOException e) {
            System.err.println("保存图书信息失败：" + e.getMessage());
        }
    }

    // 从文件加载图书信息（反序列化）
    @SuppressWarnings("unchecked")
    private void loadBooksFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            books = (ArrayList<Book>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("加载图书信息失败：" + e.getMessage());
        }
    }

    // 主菜单
    public void showMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== 图书管理系统 =====");
            System.out.println("1. 添加图书");
            System.out.println("2. 查看所有图书");
            System.out.println("3. 借书");
            System.out.println("4. 还书");
            System.out.println("5. 退出");
            System.out.print("请选择操作（1-5）：");
            int choice = scanner.nextInt();
            scanner.nextLine(); // 消费换行符

            switch (choice) {
                case 1:
                    System.out.print("请输入ISBN编号：");
                    String isbn = scanner.nextLine();
                    System.out.print("请输入书名：");
                    String title = scanner.nextLine();
                    System.out.print("请输入作者：");
                    String author = scanner.nextLine();
                    System.out.print("请输入库存数量：");
                    int stock = scanner.nextInt();
                    addBook(new Book(isbn, title, author, stock));
                    break;
                case 2:
                    viewAllBooks();
                    break;
                case 3:
                    System.out.print("请输入借书的ISBN编号：");
                    borrowBook(scanner.nextLine());
                    break;
                case 4:
                    System.out.print("请输入还书的ISBN编号：");
                    returnBook(scanner.nextLine());
                    break;
                case 5:
                    System.out.println("退出系统，再见！");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    public static void main(String[] args) {
        BookManagementSystem system = new BookManagementSystem();
        system.showMenu();
    }
}