import java.util.Scanner;
public class text5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int year = input.nextInt();
        if(year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println(year + "年是闰年");
        }
        else {
            System.out.println(year + "年不是闰年");
        }
    }
}
