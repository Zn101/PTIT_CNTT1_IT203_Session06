package ra.edu;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class User {
    private String id;
    private String username;
    private String password;
    private String email;
    public User(String id, String username, String password, String email) {
        this.id = id;
        this.username = username;
        setPassword(password);
        setEmail(email);
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public void setPassword(String password) {
        if (password != null && !password.trim().isEmpty()) {
            this.password = password;
        } else {
            System.out.println("Password không được rỗng.");
        }
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        if (email != null && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            this.email = email;
        } else {
            System.out.println("Email không hợp lệ.");
        }
    }
    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
        System.out.println("Password: ******");
        System.out.println();
    }
    public static void main(String[] args) {
        User u1 = new User("U01", "hung123", "abc123", "hung@gmail.com");
        u1.displayInfo();
        User u2 = new User("U02", "lan456", "", "lan@gmail.com");
        u2.displayInfo();
        User u3 = new User("U03", "minh789", "pass789", "minh#gmail.com");
        u3.displayInfo();
        u1.setPassword("");
        u1.setEmail("saiemail.com");
        u1.displayInfo();
    }
}

