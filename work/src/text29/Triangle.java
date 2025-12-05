package text29;

public class Triangle implements Shape {
    private double sideA; // 边长A
    private double sideB; // 边长B
    private double sideC; // 边长C

    // 构造方法：验证三边能否构成三角形
    public Triangle(double sideA, double sideB, double sideC) {
        if (!isValidTriangle(sideA, sideB, sideC)) {
            throw new IllegalArgumentException("三边无法构成三角形！");
        }
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    // 验证三角形有效性
    private boolean isValidTriangle(double a, double b, double c) {
        return (a + b > c) && (a + c > b) && (b + c > a);
    }

    @Override
    public double calculateArea() {
        // 海伦公式：面积=√[s(s-a)(s-b)(s-c)]，s=(a+b+c)/2
        double s = (sideA + sideB + sideC) / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    @Override
    public double calculatePerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public String getShapeName() {
        return "三角形";
    }

    @Override
    public void displayInfo() {
        System.out.println("图形：" + getShapeName());
        System.out.println("三边：" + sideA + "，" + sideB + "，" + sideC);
        System.out.println("面积：" + String.format("%.2f", calculateArea()));
        System.out.println("周长：" + String.format("%.2f", calculatePerimeter()));
        System.out.println("------------------------");
    }
}