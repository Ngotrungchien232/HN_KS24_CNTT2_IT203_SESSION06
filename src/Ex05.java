import java.util.Scanner;

// Lớp Book để quản lý thông tin sách
class Book {
    // Các thuộc tính của lớp (Instance variables)
    String bookId;
    String bookName;

    // Constructor có tham số trùng tên hoàn toàn với thuộc tính
    Book(String bookId, String bookName) {
        // Sử dụng this để phân biệt: "Lấy giá trị từ tham số gán vào thuộc tính của đối tượng"
        this.bookId = bookId;
        this.bookName = bookName;
    }

    // Phương thức hiển thị thông tin
    void displayBookInfo() {
        System.out.println("Mã số sách: " + this.bookId);
        System.out.println("Tên cuốn sách: " + this.bookName);
        System.out.println("---------------------------------");
    }
}

// Lớp chính để chạy chương trình
public class Ex05 {
    public static void main(String[] args) {
        Scanner scannerInput = new Scanner(System.in);

        // Tạo mảng để chứa 2 cuốn sách
        Book[] bookList = new Book[2];

        // Vòng lặp nhập dữ liệu, viết đầy đủ bước tăng biến đếm
        for (int index = 0; index < bookList.length; index = index + 1) {
            System.out.println("Nhập thông tin cho cuốn sách thứ " + (index + 1) + ":");

            System.out.print("Mã sách: ");
            String id = scannerInput.nextLine();

            System.out.print("Tên sách: ");
            String name = scannerInput.nextLine();

            // Khởi tạo đối tượng và truyền tham số vào Constructor
            bookList[index] = new Book(id, name);
        }

        // Hiển thị danh sách sách đã nhập
        System.out.println("\n--- DANH SÁCH SÁCH HIỆN CÓ ---");
        for (int index = 0; index < bookList.length; index = index + 1) {
            bookList[index].displayBookInfo();
        }

        scannerInput.close();
    }
}