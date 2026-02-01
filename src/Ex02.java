import java.util.Scanner;

// Lớp Account đại diện cho thực thể Tài khoản người dùng
class Account {
    // Các thuộc tính của tài khoản
    String username;
    String password;
    String email;

    // Constructor có tham số để khởi tạo thông tin tài khoản ban đầu
    Account(String usernameValue, String passwordValue, String emailValue) {
        this.username = usernameValue;
        this.password = passwordValue;
        this.email = emailValue;
    }

    // Phương thức đổi mật khẩu: Nhận vào mật khẩu mới và cập nhật cho thuộc tính password
    void changePassword(String newPasswordValue) {
        this.password = newPasswordValue;
        System.out.println("Thông báo: Mật khẩu đã được thay đổi thành công.");
    }

    // Phương thức hiển thị thông tin: In ra username, email và ẩn mật khẩu
    void displayAccountInfo() {
        System.out.println("Tên người dùng: " + this.username);
        System.out.println("Địa chỉ Email: " + this.email);
        System.out.println("Mật khẩu: ******** (Đã ẩn)");
        System.out.println("---------------------------------");
    }
}

// Lớp chính để chạy chương trình quản lý tài khoản
public class Ex02 {
    public static void main(String[] args) {
        Scanner scannerInput = new Scanner(System.in);

        // 1. Khởi tạo một đối tượng tài khoản mới
        Account myAccount = new Account("chien_it203", "123456", "chien.ngo@gmail.com");

        // 2. Hiển thị thông tin ban đầu
        System.out.println("--- Thông tin tài khoản ban đầu ---");
        myAccount.displayAccountInfo();

        // 3. Thực hiện hành động đổi mật khẩu thông qua đối tượng
        System.out.print("Mời bạn nhập mật khẩu mới: ");
        String newPasswordInput = scannerInput.nextLine();

        // Gọi phương thức xử lý của đối tượng
        myAccount.changePassword(newPasswordInput);

        // 4. Hiển thị lại thông tin sau khi đã thay đổi dữ liệu
        System.out.println("\n--- Thông tin tài khoản sau khi cập nhật ---");
        myAccount.displayAccountInfo();

        scannerInput.close();
    }
}