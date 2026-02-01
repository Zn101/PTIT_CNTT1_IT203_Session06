package ra.edu;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Product {

    private String productId;
    private String productName;
    private double price;

    public Product(String productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        setPrice(price);
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Giá không hợp lệ. Giá phải > 0");
        }
    }

    public void displayInfo() {
        System.out.println("Mã SP: " + productId);
        System.out.println("Tên SP: " + productName);
        System.out.println("Giá bán: " + price);
        System.out.println();
    }

    public static void main(String[] args) {

        Product p1 = new Product("SP01", "Laptop", 1500);

        System.out.println("Thông tin sản phẩm ban đầu:");
        p1.displayInfo();

        System.out.println("Thử set giá không hợp lệ (-500):");
        p1.setPrice(-500);

        System.out.println("Thông tin sản phẩm sau khi set giá:");
        p1.displayInfo();
    }
}
