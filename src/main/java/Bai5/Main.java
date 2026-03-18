package Bai5;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n===== MENU SINH VIÊN =====");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. In danh sách sinh viên");
            System.out.println("3. Tìm sinh viên GPA cao nhất");
            System.out.println("4. In tổng số sinh viên đã tạo");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng sinh viên muốn thêm: ");
                    int n = sc.nextInt();
                    for (int i = 0; i < n; i++) {
                        System.out.println("Sinh viên thứ " + (i + 1) + ":");
                        Student s = new Student();
                        s.input();
                        list.add(s);
                    }
                    break;
                case 2:
                    System.out.println("\n--- DANH SÁCH SINH VIÊN ---");
                    for (Student s : list) s.print();
                    break;
                case 3:
                    if (list.isEmpty()) {
                        System.out.println("Danh sách trống!");
                    } else {
                        Student maxGpa = list.get(0);
                        for (Student s : list) {
                            if (s.getGpa() > maxGpa.getGpa()) maxGpa = s;
                        }
                        System.out.print("Sinh viên có GPA cao nhất là: ");
                        maxGpa.print();
                    }
                    break;
                case 4:
                    System.out.println("Tổng số sinh viên hiện tại: " + Student.getTotalStudent());
                    break;
                case 0:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }
}