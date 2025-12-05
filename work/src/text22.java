import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class text22 {
    public static Map<Character, Integer> countCharOccurrences(String str) {
        Map<Character, Integer> charCountMap = new HashMap<>();

        // 遍历字符串中的每个字符
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            // 若字符已存在，次数加1；否则初始化为1
            charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);
        }

        return charCountMap;
    }

    public static void main(String[] args) {
        // 获取用户输入的字符串
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入一个字符串：");
        String input = scanner.nextLine();

        // 统计字符出现次数
        Map<Character, Integer> result = countCharOccurrences(input);

        // 输出结果
        System.out.println("\n字符出现次数统计：");
        for (Map.Entry<Character, Integer> entry : result.entrySet()) {
            System.out.println("'" + entry.getKey() + "' : " + entry.getValue() + "次");
        }

        scanner.close();
    }
}
