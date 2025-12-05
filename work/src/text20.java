import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class text20 {
    // 先创建测试文件（若不存在）
    private static void createTestFile(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            file.createNewFile(); // 创建空文件
            // 写入测试内容
            try (FileWriter writer = new FileWriter(file)) {
                writer.write("Hello world! This is a test file.\n");
                writer.write("Let's count the words here.");
            }
            System.out.println("已自动创建测试文件：" + filePath);
        }
    }

    public static int countWords(String filePath) {
        // 先检查并创建文件
        try {
            createTestFile(filePath);
        } catch (IOException e) {
            System.err.println("创建测试文件失败：" + e.getMessage());
            return 0;
        }

        int wordCount = 0;
        String wordSeparator = "[\\s\\p{Punct}]+";

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] words = line.split(wordSeparator);
                for (String word : words) {
                    if (!word.isEmpty()) {
                        wordCount++;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("读取文件时发生错误：" + e.getMessage());
        }

        return wordCount;
    }

    public static void main(String[] args) {
        String filePath = "test.txt"; // 相对路径，会在当前目录创建
        int count = countWords(filePath);
        System.out.println("文件中的单词数量：" + count);
    }
}