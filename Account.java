package ra.edu;

import java.util.Scanner;

public class Account {
    private String username;
    private String password;
    private String email;
    public Account(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }
    public void changePassword(String newPassword) {
        this.password = newPassword;
        System.out.println("Đổi mật khẩu thành công.");
    }
    public void displayInfo() {
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
        System.out.println("Password: ******");
        System.out.println();
    }
    public static void main(String[] args) {
        Account acc1 = new Account("hung123", "abc123", "hung@gmail.com");
        System.out.println("Thông tin ban đầu:");
        acc1.displayInfo();
        acc1.changePassword("newpass456");
        System.out.println("Thông tin sau khi đổi mật khẩu:");
        acc1.displayInfo();
    }
}