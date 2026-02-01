// lớp Employee
class Employee {

    // các thuộc tính của nhân viên
    private String employeeCode;
    private String employeeName;
    private double salary;

    // constructor không tham số
    // dùng khi chưa có thông tin cụ thể
    public Employee() {
        this.employeeCode = "chưa có mã";
        this.employeeName = "chưa có tên";
        this.salary = 0;
    }

    // constructor có mã và tên
    public Employee(String employeeCode, String employeeName) {
        this.employeeCode = employeeCode;
        this.employeeName = employeeName;
        this.salary = 0;
    }

    // constructor có đầy đủ mã, tên, lương
    public Employee(String employeeCode, String employeeName, double salary) {
        this.employeeCode = employeeCode;
        this.employeeName = employeeName;
        this.salary = salary;
    }

    // phương thức hiển thị thông tin nhân viên
    public void displayInfo() {
        System.out.println("mã nhân viên: " + employeeCode);
        System.out.println("tên nhân viên: " + employeeName);
        System.out.println("lương: " + salary);
        System.out.println("----------------------");
    }
}

// lớp Main để chạy chương trình
public class Ex04 {
    public static void main(String[] args) {

        // tạo nhân viên bằng constructor không tham số
        Employee employee1 = new Employee();

        // tạo nhân viên bằng constructor có mã và tên
        Employee employee2 = new Employee("nv01", "nguyễn văn a");

        // tạo nhân viên bằng constructor có đầy đủ thông tin
        Employee employee3 = new Employee("nv02", "trần thị b", 15000000);

        // hiển thị thông tin từng nhân viên
        employee1.displayInfo();
        employee2.displayInfo();
        employee3.displayInfo();
    }
}
