import java.util.Scanner;

public class Book {
    // Khai báo các thuộc tính theo yêu cầu [cite: 153, 154]
    private int id;
    private String title;
    private String author;
    private double price; // Tài liệu yêu cầu kiểu double [cite: 154]

    // Constructor không tham số [cite: 175]
    public Book() {
    }

    // Constructor đầy đủ tham số
    public Book(int id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Các Getter và Setter [cite: 174]
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Hàm nhập thông tin sách [cite: 228]
    public void input() {
        Scanner x = new Scanner(System.in);
        System.out.print("Nhập mã sách: ");
        this.id = Integer.parseInt(x.nextLine()); // Dùng parseInt để tránh lỗi trôi lệnh
        System.out.print("Nhập tên sách: ");
        this.title = x.nextLine();
        System.out.print("Nhập tên tác giả: ");
        this.author = x.nextLine();
        System.out.print("Nhập đơn giá: ");
        this.price = x.nextDouble(); // Nhập số thực cho giá
    }

    // Hàm xuất thông tin sách [cite: 242]
    public void output() {
        // Sử dụng Text Block và formatted string như hướng dẫn
        String msg = """
                BOOK: id= %d, title= %s, author= %s, price= %.2f 
                """.formatted(id, title, author, price);
        System.out.print(msg);
    }
}
