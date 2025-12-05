import java.util.Scanner;
import java.util.TreeSet;
public class text27 {
    public static void main(String[] args) {
        // 创建TreeSet集合（默认升序排序）
        TreeSet<Integer> numberSet = new TreeSet<>();

        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一组整数（输入非整数结束）：");

        // 读取输入的整数并添加到TreeSet
        while (scanner.hasNextInt()) {
            int num = scanner.nextInt();
            numberSet.add(num);
        }

        // 输出排序后的结果（TreeSet自动升序排列）
        System.out.println("\n按升序排列的整数：");
        for (int num : numberSet) {
            System.out.print(num + " ");
        }

        // 额外功能：输出降序结果（可选）
        System.out.println("\n\n按降序排列的整数：");
        for (int num : numberSet.descendingSet()) {
            System.out.print(num + " ");
        }

        scanner.close();
    }
}
