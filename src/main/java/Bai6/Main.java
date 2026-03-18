package Bai6;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> warehouse = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n===== MENU SẢN PHẨM =====");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. In danh sách sản phẩm");
            System.out.println("3. Tìm sản phẩm theo khoảng giá");
            System.out.println("4. Thống kê số sản phẩm đã tạo");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Product p = new Product();
                    p.input();
                    warehouse.add(p);
                    break;
                case 2:
                    System.out.println("\n--- DANH SÁCH TRONG KHO ---");
                    for (Product prod : warehouse) prod.print();
                    break;
                case 3:
                    System.out.print("Nhập giá tối thiểu: ");
                    double min = sc.nextDouble();
                    System.out.print("Nhập giá tối đa: ");
                    double max = sc.nextDouble();
                    System.out.println("\n--- KẾT QUẢ TÌM KIẾM ---");
                    for (Product prod : warehouse) {
                        if (prod.getPrice() >= min && prod.getPrice() <= max) {
                            prod.print();
                        }
                    }
                    break;
                case 4:
                    System.out.println("Tổng số sản phẩm đã tạo (AUTO_ID): " + Product.getAutoId());
                    break;
                case 0:
                    System.out.println("Đang thoát chương trình...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }
}
