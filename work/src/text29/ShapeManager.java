package text29;

import java.util.ArrayList;
import java.util.List;

public class ShapeManager {
    public static void main(String[] args) {
        // 创建图形列表（接口引用指向实现类对象，体现多态）
        List<Shape> shapeList = new ArrayList<>();
        shapeList.add(new Circle(5));          // 半径5的圆形
        shapeList.add(new Rectangle(4, 6));    // 宽4高6的矩形
        shapeList.add(new Triangle(3, 4, 5));  // 直角三角形（3,4,5）

        // 遍历图形，统一调用接口方法（多态特性）
        System.out.println("===== 图形信息汇总 =====");
        for (Shape shape : shapeList) {
            shape.displayInfo();
        }
    }
}