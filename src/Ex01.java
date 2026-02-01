import java.util.Scanner;

// Lớp Student đóng vai trò là cái khuôn, không để public khi viết chung file
class Student {
    // Các thuộc tính của sinh viên
    String studentId;
    String studentName;
    int birthYear;
    double averageScore;

    // Constructor có tham số để gán dữ liệu ngay khi tạo đối tượng
    Student(String studentIdValue, String studentNameValue, int birthYearValue, double averageScoreValue) {
        this.studentId = studentIdValue;
        this.studentName = studentNameValue;
        this.birthYear = birthYearValue;
        this.averageScore = averageScoreValue;
    }

    // Phương thức hiển thị thông tin
    void displayInformation() {
        System.out.println("Mã sinh viên: " + this.studentId);
        System.out.println("Họ tên: " + this.studentName);
        System.out.println("Năm sinh: " + this.birthYear);
        System.out.println("Điểm trung bình: " + this.averageScore);
        System.out.println("---------------------------------");
    }
}

// Lớp chính chứa hàm main để chạy chương trình
public class Ex01{
    public static void main(String[] args) {
        // Khởi tạo đối tượng sinh viên số 1
        Student student1 = new Student("B2101234", "Nguyen Van A", 2005, 8.5);

        // Khởi tạo đối tượng sinh viên số 2
        Student student2 = new Student("B2105678", "Le Thi B", 2004, 7.8);

        // Gọi phương thức hiển thị của từng đối tượng
        System.out.println("--- Dữ liệu sinh viên thứ nhất ---");
        student1.displayInformation();

        System.out.println("--- Dữ liệu sinh viên thứ hai ---");
        student2.displayInformation();
    }
}