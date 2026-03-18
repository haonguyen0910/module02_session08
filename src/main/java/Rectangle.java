public class Rectangle {
    private double width;
    private double height;

    // Constructor có tham số
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Phương thức tính diện tích
    public double getArea() {
        return this.width * this.height;
    }

    // Phương thức tính chu vi
    public double getPerimeter() {
        return 2 * (this.width + this.height);
    }

    // Getter cho width và height
    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    // Phương thức toString để mô tả đối tượng
    @Override
    public String toString() {
        return "width=" + width + ", height=" + height;
    }
}
