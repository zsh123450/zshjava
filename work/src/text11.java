import java.io.*;
import java.util.Scanner;
public class text11 {
    public static void main(String[] args) {
        // 指定文件路径
        String filePath = "user_input.txt";

        // 获取用户输入
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入要写入文件的内容：");
        String userInput = scanner.nextLine();

        // 写入文件
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(userInput);
            System.out.println("内容已成功写入文件！");
        } catch (IOException e) {
            System.err.println("写入文件时发生错误：" + e.getMessage());
        }

        // 从文件读取内容并输出
        System.out.println("\n从文件中读取的内容：");
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("读取文件时发生错误：" + e.getMessage());
        }

        scanner.close();
    }
}
