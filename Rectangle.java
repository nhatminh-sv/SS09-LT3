public class Rectangle {

    // Thuộc tính private
    private double width;
    private double height;

    // Constructor
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Getter & Setter
    public double getWidth()          { return width; }
    public double getHeight()         { return height; }
    public void setWidth(double w)    { this.width = w; }
    public void setHeight(double h)   { this.height = h; }

    // Tính diện tích
    public double getArea() {
        return width * height;
    }

    // Tính chu vi
    public double getPerimeter() {
        return (width + height) * 2;
    }

    // In thông tin (optional)
    public void printInfo() {
        System.out.println("+--------------------------+");
        System.out.println("| Thông tin hình chữ nhật  |");
        System.out.println("+--------------------------+");
        System.out.println("  Chiều rộng  : " + width);
        System.out.println("  Chiều cao   : " + height);
        System.out.println("  Diện tích   : " + getArea());
        System.out.println("  Chu vi      : " + getPerimeter());
        System.out.println("+--------------------------+");
    }
}