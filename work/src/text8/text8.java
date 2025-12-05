package text8;// ProductManagementSystem.java
import java.util.ArrayList;
import java.util.Scanner;

public class text8 {

    private static final ArrayList<Product> productList = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean isRunning = true;
        System.out.println("===== 简单商品管理系统 =====");
        while (isRunning) {
            System.out.println("\n请选择操作：");
            System.out.println("1. 添加商品");
            System.out.println("2. 查询所有商品");
            System.out.println("3. 根据ID查询商品");
            System.out.println("4. 退出系统");
            System.out.print("请输入选项（1-4）：");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    queryAllProducts();
                    break;
                case 3:
                    queryProductById();
                    break;
                case 4:
                    isRunning = false;
                    System.out.println("感谢使用，系统已退出！");
                    break;
                default:
                    System.out.println("输入错误，请选择1-4之间的选项！");
            }
        }

        scanner.close();
    }


    private static void addProduct() {
        System.out.println("\n===== 添加商品 =====");
        System.out.print("请输入商品ID：");
        int id = scanner.nextInt();
        scanner.nextLine();
        if (isProductIdExists(id)) {
            System.out.println("错误：商品ID " + id + " 已存在，无法添加！");
            return;
        }
        System.out.print("请输入商品名称：");
        String name = scanner.nextLine();
        System.out.print("请输入商品价格：");
        double price = scanner.nextDouble();
        Product newProduct = new Product(id, name, price);
        productList.add(newProduct);
        System.out.println("商品添加成功！");
    }
    private static void queryAllProducts() {
        System.out.println("\n===== 所有商品列表 =====");
        if (productList.isEmpty()) {
            System.out.println("当前暂无商品！");
            return;
        }
        for (Product product : productList) {
            System.out.println(product);
        }
    }
    private static void queryProductById() {
        System.out.println("\n===== 根据ID查询商品 =====");
        System.out.print("请输入要查询的商品ID：");
        int targetId = scanner.nextInt();
        Product foundProduct = null;
        for (Product product : productList) {
            if (product.getId() == targetId) {
                foundProduct = product;
                break;
            }
        }
        if (foundProduct != null) {
            System.out.println("查询到的商品信息：");
            System.out.println(foundProduct);
        } else {
            System.out.println("未找到商品ID为 " + targetId + " 的商品！");
        }
    }
    private static boolean isProductIdExists(int id) {
        for (Product product : productList) {
            if (product.getId() == id) {
                return true;
            }
        }
        return false;
    }
}