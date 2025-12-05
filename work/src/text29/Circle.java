package text29;

public class Circle implements Shape {
    private static final double PI = Math.PI;
    private double radius; // 半径

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * PI * radius;
    }

    @Override
    public String getShapeName() {
        return "圆形";
    }

    @Override
    public void displayInfo() {
        System.out.println("图形：" + getShapeName());
        System.out.println("半径：" + radius);
        System.out.println("面积：" + String.format("%.2f", calculateArea()));
        System.out.println("周长：" + String.format("%.2f", calculatePerimeter()));
        System.out.println("------------------------");
    }
}