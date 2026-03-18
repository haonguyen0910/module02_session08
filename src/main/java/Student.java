public class Student {
    int id;
    String name;
    int age;

    // Constructor
    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // Hàm hiển thị thông tin
    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        // Tạo đối tượng Student
        Student sv1 = new Student(1, "Nguyen Van A", 20);

        // In thông tin
        sv1.display();

        // Bạn có thể tạo thêm object nếu muốn
        Student sv2 = new Student(2, "Tran Thi B", 22);
        sv2.display();
    }
}
