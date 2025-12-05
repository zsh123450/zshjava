package text31;

import java.io.Serializable;
import java.util.Objects;

// 实现Serializable接口支持序列化
public class Book implements Serializable {
    private String isbn;       // ISBN编号
    private String title;      // 书名
    private String author;     // 作者
    private int stock;         // 库存数量

    public Book(String isbn, String title, String author, int stock) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.stock = stock;
    }

    // 借书操作
    public boolean borrowBook() {
        if (stock > 0) {
            stock--;
            return true;
        }
        return false;
    }

    // 还书操作
    public void returnBook() {
        stock++;
    }

    // Getter和Setter方法
    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    // 重写toString方便展示
    @Override
    public String toString() {
        return String.format("ISBN：%s，书名：%s，作者：%s，库存：%d",
                isbn, title, author, stock);
    }

    // 重写equals和hashCode（基于ISBN）
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(isbn, book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
}