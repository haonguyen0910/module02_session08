public class TestRectangle {
    public static void main(String[] args) {
        // 1. Tạo 3 đối tượng Rectangle
        Rectangle r1 = new Rectangle(3, 4);
        Rectangle r2 = new Rectangle(5, 2);
        Rectangle r3 = new Rectangle(4.5, 3.5);

        Rectangle[] rectangles = {r1, r2, r3};

        // 2. In thông tin từng hình
        for (int i = 0; i < rectangles.length; i++) {
            System.out.printf("Rectangle %d: %s, area=%.1f, perimeter=%.1f\n",
                    (i + 1), rectangles[i].toString(), rectangles[i].getArea(), rectangles[i].getPerimeter());
        }

        // 3. Tìm diện tích lớn nhất
        Rectangle maxRect = rectangles[0];
        for (int i = 1; i < rectangles.length; i++) {
            if (rectangles[i].getArea() > maxRect.getArea()) {
                maxRect = rectangles[i];
            }
        }

        // 4. In kết quả cuối cùng
        System.out.println("--------------------------------------------------");
        System.out.printf("Largest area = %.2f (Rectangle: %s)\n",
                maxRect.getArea(), maxRect.toString());
    }
}
