package ra.edu;

import java.util.Random;
import java.util.Scanner;

public class Employee {
    private String empId;
    private String empName;
    private double salary;
    public Employee() {
        this.empId = "Chưa có";
        this.empName = "Chưa có";
        this.salary = 0;
    }
    public Employee(String empId, String empName) {
        this.empId = empId;
        this.empName = empName;
        this.salary = 0;
    }
    public Employee(String empId, String empName, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }
    public void displayInfo() {
        System.out.println("Mã NV: " + empId);
        System.out.println("Tên NV: " + empName);
        System.out.println("Lương: " + salary);
        System.out.println();
    }
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee("NV01", "Nguyen Van A");
        Employee e3 = new Employee("NV02", "Tran Thi B", 1500);
        System.out.println("Nhân viên 1:");
        e1.displayInfo();
        System.out.println("Nhân viên 2:");
        e2.displayInfo();
        System.out.println("Nhân viên 3:");
        e3.displayInfo();
    }
}
