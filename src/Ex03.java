import java.util.Scanner;

// Lớp Product đại diện cho thực thể Sản phẩm trong hệ thống
class Product {
    // Sử dụng private để đóng gói, ngăn chặn truy cập trực tiếp từ bên ngoài
    private String productId;
    private String productName;
    private double productPrice;

    // Constructor để khởi tạo thông tin ban đầu
    Product(String productIdValue, String productNameValue, double productPriceValue) {
        this.productId = productIdValue;
        this.productName = productNameValue;
        // Gọi setter ngay trong constructor để đảm bảo giá khởi tạo cũng phải đúng quy tắc
        this.setProductPrice(productPriceValue);
    }

    // Các phương thức Getter (Lấy dữ liệu)
    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    // Các phương thức Setter (Gán dữ liệu)
    public void setProductId(String productIdValue) {
        this.productId = productIdValue;
    }

    public void setProductName(String productNameValue) {
        this.productName = productNameValue;
    }

    // Setter cho giá bán có chứa logic kiểm tra dữ liệu hợp lệ
    public void setProductPrice(double productPriceValue) {
        if (productPriceValue > 0) {
            this.productPrice = productPriceValue;
        } else {
            System.out.println("Lỗi: Giá bán phải lớn hơn 0. Dữ liệu không được thay đổi.");
        }
    }

    // Phương thức hiển thị thông tin sản phẩm
    void displayProductInfo() {
        System.out.println("Mã sản phẩm: " + this.productId);
        System.out.println("Tên sản phẩm: " + this.productName);
        System.out.println("Giá bán hiện tại: " + this.productPrice);
        System.out.println("---------------------------------------");
    }
}

// Lớp chính để chạy chương trình quản lý sản phẩm
public class Ex03 {
    public static void main(String[] args) {
        Scanner scannerInput = new Scanner(System.in);

        // 1. Khởi tạo một sản phẩm với dữ liệu hợp lệ ban đầu
        Product myProduct = new Product("P001", "Laptop Gaming", 25000000);
        System.out.println("--- Thông tin sản phẩm ban đầu ---");
        myProduct.displayProductInfo();

        // 2. Thử cập nhật giá mới hợp lệ
        System.out.print("Nhập giá mới hợp lệ cho sản phẩm: ");
        double validPrice = scannerInput.nextDouble();
        myProduct.setProductPrice(validPrice);
        myProduct.displayProductInfo();

        // 3. Thử cập nhật giá không hợp lệ (ví dụ số âm hoặc bằng 0)
        System.out.print("Thử nhập giá không hợp lệ (ví dụ: -500): ");
        double invalidPrice = scannerInput.nextDouble();

        // Quan sát kết quả: Logic trong Setter sẽ ngăn chặn việc gán giá trị này
        myProduct.setProductPrice(invalidPrice);

        System.out.println("\n--- Thông tin sản phẩm sau khi thử gán giá sai ---");
        // Giá bán vẫn sẽ giữ nguyên giá cũ, không bị đổi thành số âm
        myProduct.displayProductInfo();

        scannerInput.close();
    }
}