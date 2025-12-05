package text24; // 必须与包名一致

import java.io.InputStream;
import java.util.Properties;

public class text24 {
    public static void main(String[] args) {
        Properties properties = new Properties();

        // 读取text24包下的config.properties文件
        // 路径格式：/包名/文件名（包名用.分隔，对应目录层级）
        String configPath = "/text24/config.properties";

        try (InputStream input = text24.class.getResourceAsStream(configPath)) {
            if (input == null) {
                System.err.println("错误：在text24包下找不到config.properties文件");
                return;
            }

            // 加载配置文件
            properties.load(input);

            // 读取配置项（支持指定默认值）
            String appName = properties.getProperty("app.name");
            String appVersion = properties.getProperty("app.version");
            String dbHost = properties.getProperty("db.host");
            String dbPort = properties.getProperty("db.port");
            String dbUser = properties.getProperty("db.user");
            String dbPass = properties.getProperty("db.pass", "default123"); // 键不存在时用默认值

            // 输出配置
            System.out.println("===== 读取text24包下的配置 =====");
            System.out.println("应用名称：" + appName);
            System.out.println("应用版本：" + appVersion);
            System.out.println("数据库地址：" + dbHost + ":" + dbPort);
            System.out.println("数据库用户：" + dbUser);
            System.out.println("数据库密码：" + dbPass);

        } catch (Exception e) {
            System.err.println("读取配置文件失败：" + e.getMessage());
            e.printStackTrace();
        }
    }
}