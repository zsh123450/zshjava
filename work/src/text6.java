import java.util.Scanner;
public class text6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double a = input.nextDouble();
        String op = input.next();
        double b = input.nextDouble();
        double c ;
        switch (op) {
            case "+":
                c = a + b;
                System.out.println(c);
                break;
            case "-":
                c = a - b;
                System.out.println(c);
                break;
            case "*":
                c = a * b;
                System.out.println(c);
                break;
            case "/":
                if (b != 0) {
                    c = a / b;
                    System.out.println(c);
                } else {
                    System.out.println("除数不能为0！");
                }
                break;
            default:
                System.out.println("请输入正确的运算符");

        }
    }

}