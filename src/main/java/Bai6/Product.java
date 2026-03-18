package Bai6;

import java.util.Scanner;

public class Product {
    private int id;
    private String name;
    private double price;

    // Thuộc tính static: dùng chung cho tất cả đối tượng để tự tăng ID
    private static int AUTO_ID = 1;

    // Thuộc tính final: hằng số không thể thay đổi
    private final String WAREHOUSE_CODE = "KHO-01";

    // Constructor không tham số
    public Product() {
    }

    // Constructor có tham số
    public Product(String name, double price) {
        this.id = AUTO_ID++; // Gán ID hiện tại rồi mới tăng AUTO_ID lên 1
        this.name = name;
        this.price = price;
    }

    public void input() {
        Scanner sc = new Scanner(System.in);
        this.id = AUTO_ID++; // Tự động gán ID khi nhập mới
        System.out.print("Nhập tên sản phẩm: ");
        this.name = sc.nextLine();
        System.out.print("Nhập giá sản phẩm: ");
        this.price = sc.nextDouble();
    }

    public void print() {
        System.out.printf("[%s] ID: %d | Tên: %-15s | Giá: %.2f\n",
                WAREHOUSE_CODE, id, name, price);
    }

    public double getPrice() {
        return price;
    }

    public static int getAutoId() {
        return AUTO_ID - 1; // Trả về tổng số sản phẩm đã tạo
    }
}
