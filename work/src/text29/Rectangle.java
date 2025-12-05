package text29;

public class Rectangle implements Shape {
    private double width;  // 宽
    private double height; // 高

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (width + height);
    }

    @Override
    public String getShapeName() {
        return "矩形";
    }

    @Override
    public void displayInfo() {
        System.out.println("图形：" + getShapeName());
        System.out.println("宽：" + width + "，高：" + height);
        System.out.println("面积：" + String.format("%.2f", calculateArea()));
        System.out.println("周长：" + String.format("%.2f", calculatePerimeter()));
        System.out.println("------------------------");
    }
}