package text9;

import java.util.Scanner;
public class text9 {
    public static void checkAge(int age) throws NegativeNumberException {
        if (age < 0) {

            throw new NegativeNumberException("年龄不能为负数，你输入的年龄是: " + age);
        }
        System.out.println("年龄验证通过，你输入的年龄是: " + age);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("请输入你的年龄：");
        int userAge = scanner.nextInt();
        try {
            // 调用可能会抛出异常的方法
            checkAge(userAge);
        } catch (NegativeNumberException e) {
            // 捕获并处理我们自定义的异常
            System.out.println("【错误】" + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
