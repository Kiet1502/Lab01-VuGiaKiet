import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        // Khởi tạo danh sách sách
        List<Book> listBook = new ArrayList<>();
        Scanner x = new Scanner(System.in);

        // Menu hiển thị
        String msg = """
                -----------------------------------
                CHƯƠNG TRÌNH QUẢN LÝ SÁCH
                1. Thêm 1 cuốn sách
                2. Xóa 1 cuốn sách
                3. Thay đổi thông tin sách
                4. Xuất thông tin danh sách
                5. Tìm sách có từ 'Lập trình'
                6. Lấy tối đa K sách theo giá P
                7. Tìm kiếm theo danh sách tác giả
                0. Thoát
                -----------------------------------
                Chọn chức năng: """;

        int chon = 0;
        do {
            System.out.print(msg);
            chon = x.nextInt();

            // Sử dụng Switch Expression
            switch (chon) {
                case 1 -> {
                    System.out.println("--- 1. THÊM SÁCH MỚI ---");
                    Book newBook = new Book();
                    newBook.input(); // Gọi hàm nhập từ class Book
                    listBook.add(newBook);
                    System.out.println("-> Đã thêm sách thành công!");
                }
                case 2 -> {
                    System.out.println("--- 2. XÓA SÁCH ---");
                    System.out.print("Nhập vào mã sách cần xóa: ");
                    int bookid = x.nextInt();

                    // Tìm sách bằng Stream và xóa
                    try {
                        Book find = listBook.stream()
                                .filter(p -> p.getId() == bookid)
                                .findFirst()
                                .orElseThrow(() -> new RuntimeException("-> Không tìm thấy mã sách này!"));
                        listBook.remove(find);
                        System.out.println("-> Đã xóa sách thành công!");
                    } catch (RuntimeException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 3 -> {
                    System.out.println("--- 3. THAY ĐỔI THÔNG TIN ---");
                    System.out.print("Nhập vào mã sách cần sửa: ");
                    int bookid = x.nextInt();
                    // Tìm sách để sửa
                    listBook.stream()
                            .filter(p -> p.getId() == bookid)
                            .findFirst()
                            .ifPresentOrElse(book -> {
                                System.out.println("Nhập thông tin mới cho sách:");
                                book.input(); // Nhập đè thông tin mới
                                System.out.println("-> Cập nhật thành công!");
                            }, () -> System.out.println("-> Không tìm thấy sách để sửa!"));
                }
                case 4 -> {
                    System.out.println("--- 4. DANH SÁCH SÁCH ---");
                    if (listBook.isEmpty()) {
                        System.out.println("(Danh sách trống)");
                    } else {
                        // In danh sách dùng Method Reference
                        listBook.forEach(Book::output);
                    }
                }
                case 5 -> {
                    System.out.println("--- 5. TÌM SÁCH 'LẬP TRÌNH' ---");
                    // Lọc sách có tiêu đề chứa "Lập trình"
                    List<Book> list5 = listBook.stream()
                            .filter(u -> u.getTitle().toLowerCase().contains("lập trình"))
                            .toList();

                    if (list5.isEmpty()) System.out.println("-> Không tìm thấy sách nào.");
                    else list5.forEach(Book::output);
                }
                case 6 -> {
                    System.out.println("--- 6. LẤY SÁCH THEO GIÁ (TỐI ĐA K CUỐN) ---");
                    System.out.print("Nhập số lượng sách cần lấy (K): ");
                    int k = x.nextInt();
                    System.out.print("Nhập mức giá tối đa (P): ");
                    double p = x.nextDouble();

                    System.out.println("-> Kết quả lọc:");
                    // Kết hợp filter và limit
                    listBook.stream()
                            .filter(book -> book.getPrice() <= p)
                            .limit(k)
                            .forEach(Book::output);
                }
                case 7 -> {
                    System.out.println("--- 7. TÌM THEO NHIỀU TÁC GIẢ ---");
                    System.out.print("Nhập tên các tác giả (ngăn cách bởi dấu phẩy): ");
                    x.nextLine(); // Xóa bộ nhớ đệm dòng
                    String inputStr = x.nextLine();

                    // Xử lý chuỗi nhập vào đưa vào Set
                    Set<String> authorsToFind = new HashSet<>();
                    for (String s : inputStr.split(",")) {
                        authorsToFind.add(s.trim().toLowerCase());
                    }

                    System.out.println("-> Các sách tìm thấy:");
                    // Lọc sách có tác giả nằm trong Set
                    listBook.stream()
                            .filter(book -> authorsToFind.contains(book.getAuthor().toLowerCase()))
                            .forEach(Book::output);
                }
                case 0 -> System.out.println("Đã thoát chương trình.");
                default -> System.out.println("Chức năng không tồn tại, vui lòng chọn lại!");
            }
            System.out.println(); // Xuống dòng cho đẹp
        } while (chon != 0);
    }
}