import java.util.Scanner;
public class text4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        for(int i=1;i<=9;i++){
            for(int j=1;j<=i;j++){
                int num=j*i;
                System.out.print(j+"*"+i+"="+num+" ");
            }
            System.out.println();
        }
    }
}
