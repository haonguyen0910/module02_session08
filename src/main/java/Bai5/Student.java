package Bai5;

import java.util.Scanner;

public class Student {
    private int id;
    private String name;
    private double gpa;

    // Thuộc tính static để đếm số lượng sinh viên
    private static int countStudent = 0;

    // Hằng số hệ số điểm
    private final double SCORE_FACTOR = 0.25;

    // Constructor không tham số
    public Student() {
        countStudent++;
    }

    // Constructor có 3 tham số - sử dụng this() để gọi constructor không tham số
    public Student(int id, String name, double gpa) {
        this();
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã số: ");
        this.id = sc.nextInt();
        sc.nextLine(); // Đọc bỏ dòng trống
        System.out.print("Nhập họ tên: ");
        this.name = sc.nextLine();
        System.out.print("Nhập điểm trung bình: ");
        this.gpa = sc.nextDouble();
    }

    public void print() {
        System.out.printf("ID: %d | Tên: %-15s | GPA: %.2f | Quy đổi: %.2f\n",
                id, name, gpa, (gpa * SCORE_FACTOR));
    }

    public double getGpa() {
        return gpa;
    }

    // Phương thức static để trả về tổng số sinh viên
    public static int getTotalStudent() {
        return countStudent;
    }
}
