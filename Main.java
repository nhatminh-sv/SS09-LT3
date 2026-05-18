import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Nhập giá trị từ người dùng
        System.out.print("Nhập chiều rộng (width)  : ");
        double width = scanner.nextDouble();

        System.out.print("Nhập chiều cao  (height) : ");
        double height = scanner.nextDouble();

        // Kiểm tra giá trị hợp lệ
        if (width <= 0 || height <= 0) {
            System.out.println("❌ Lỗi: width và height phải lớn hơn 0!");
            return;
        }

        // Tạo đối tượng Rectangle
        Rectangle rect = new Rectangle(width, height);

        // Gọi các phương thức
        double area      = rect.getArea();
        double perimeter = rect.getPerimeter();

        // In kết quả
        System.out.println();
        System.out.println("Diện tích  (area)      : " + area);
        System.out.println("Chu vi     (perimeter) : " + perimeter);
        System.out.println();

        // In thông tin đầy đủ
        rect.printInfo();

        scanner.close();
    }
}