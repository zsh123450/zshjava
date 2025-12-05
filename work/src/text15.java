import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
public class text15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        // 输入数字（以非数字结束输入）
        System.out.println("请输入一组数字（输入非数字结束）：");
        while (scanner.hasNextInt()) {
            list.add(scanner.nextInt());
        }

        System.out.println("去重前的列表：" + list);

        // 利用HashSet去重
        Set<Integer> set = new HashSet<>(list);
        ArrayList<Integer> deduplicatedList = new ArrayList<>(set);

        System.out.println("去重后的列表：" + deduplicatedList);

        scanner.close();
    }
}
