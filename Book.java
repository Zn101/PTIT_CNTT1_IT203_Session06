package ra.edu;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Book {
    private String bookId;
    private String title;
    private String author;
    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }
    public void displayInfo() {
        System.out.println("Mã sách: " + bookId);
        System.out.println("Tên sách: " + title);
        System.out.println("Tác giả: " + author);
        System.out.println();
    }
    public static void main(String[] args) {
        Book b1 = new Book("B01", "Java Basics", "Nguyen Van A");
        b1.displayInfo();
    }
}