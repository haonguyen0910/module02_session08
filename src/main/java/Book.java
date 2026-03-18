public class Book {
    String title;
    String author;
    double price;

    // Constructor dùng this
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Hàm hiển thị thông tin
    public void display() {
        System.out.println("Title: " + title + ", Author: " + author + ", Price: " + price);
    }

    public static void main(String[] args) {
        // Tạo object
        Book b1 = new Book("Java Core", "Nguyen Van A", 99.5);

        // In thông tin
        b1.display();
    }
}
