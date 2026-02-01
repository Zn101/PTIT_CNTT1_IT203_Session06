package ra.edu;

import java.util.Scanner;
import java.util.HashSet;

public class Student{
    private String studentId;
    private String fullName;
    private int birthYear;
    private double gpa;

    public Student(String studentId, String fullName, int birthYear, double gpa) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.birthYear = birthYear;
        this.gpa = gpa;
    }

    public void displayInfo() {
        System.out.println("Mã sinh viên: " + studentId);
        System.out.println("Họ tên: " + fullName);
        System.out.println("Năm sinh: " + birthYear);
        System.out.println("Điểm trung bình: " + gpa);
        System.out.println();
    }

    public static void main(String[] args) {

        Student sv1 = new Student("SV001", "Nguyen Van A", 2004, 8.5);
        Student sv2 = new Student("SV002", "Tran Thi B", 2003, 7.9);

        sv1.displayInfo();
        sv2.displayInfo();
    }
}
