package text32;

import java.io.*;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BankSystem {
    private Map<String, BankAccount> accounts; // 存储账户（key：账户ID）
    private static final String FILE_PATH = "bank_accounts.dat"; // 持久化文件路径

    public BankSystem() {
        accounts = new HashMap<>();
        loadAccountsFromFile(); // 初始化时加载数据
    }

    // 创建账户
    public void createAccount(String accountId, String username, BigDecimal initialBalance) {
        if (!accounts.containsKey(accountId)) {
            BankAccount account = new BankAccount(accountId, username, initialBalance);
            accounts.put(accountId, account);
            saveAccountsToFile();
            System.out.println("账户创建成功！" + account);
        } else {
            System.out.println("账户ID已存在，创建失败！");
        }
    }

    // 存款操作
    public void deposit(String accountId, BigDecimal amount) {
        BankAccount account = accounts.get(accountId);
        if (account != null) {
            account.deposit(amount);
            saveAccountsToFile();
        } else {
            System.out.println("账户不存在！");
        }
    }

    // 取款操作
    public void withdraw(String accountId, BigDecimal amount) {
        BankAccount account = accounts.get(accountId);
        if (account != null) {
            if (account.withdraw(amount)) {
                saveAccountsToFile();
            }
        } else {
            System.out.println("账户不存在！");
        }
    }

    // 查询账户余额
    public void checkBalance(String accountId) {
        BankAccount account = accounts.get(accountId);
        if (account != null) {
            System.out.println("当前余额：" + account.getBalance());
        } else {
            System.out.println("账户不存在！");
        }
    }

    // 查看所有账户
    public void viewAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("暂无账户信息！");
            return;
        }
        System.out.println("\n===== 所有账户信息 =====");
        for (BankAccount account : accounts.values()) {
            System.out.println(account);
        }
    }

    // 保存账户信息到文件（序列化）
    private void saveAccountsToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.err.println("保存账户信息失败：" + e.getMessage());
        }
    }

    // 从文件加载账户信息（反序列化）
    @SuppressWarnings("unchecked")
    private void loadAccountsFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            accounts = (HashMap<String, BankAccount>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("加载账户信息失败：" + e.getMessage());
        }
    }

    // 主菜单
    public void showMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== 银行账户管理系统 =====");
            System.out.println("1. 创建账户");
            System.out.println("2. 存款");
            System.out.println("3. 取款");
            System.out.println("4. 查询余额");
            System.out.println("5. 查看所有账户");
            System.out.println("6. 测试多线程操作");
            System.out.println("7. 退出");
            System.out.print("请选择操作（1-7）：");
            int choice = scanner.nextInt();
            scanner.nextLine(); // 消费换行符

            switch (choice) {
                case 1:
                    System.out.print("请输入账户ID：");
                    String accountId = scanner.nextLine();
                    System.out.print("请输入用户名：");
                    String username = scanner.nextLine();
                    System.out.print("请输入初始余额：");
                    BigDecimal initialBalance = scanner.nextBigDecimal();
                    createAccount(accountId, username, initialBalance);
                    break;
                case 2:
                    System.out.print("请输入账户ID：");
                    accountId = scanner.nextLine();
                    System.out.print("请输入存款金额：");
                    BigDecimal depositAmount = scanner.nextBigDecimal();
                    deposit(accountId, depositAmount);
                    break;
                case 3:
                    System.out.print("请输入账户ID：");
                    accountId = scanner.nextLine();
                    System.out.print("请输入取款金额：");
                    BigDecimal withdrawAmount = scanner.nextBigDecimal();
                    withdraw(accountId, withdrawAmount);
                    break;
                case 4:
                    System.out.print("请输入账户ID：");
                    accountId = scanner.nextLine();
                    checkBalance(accountId);
                    break;
                case 5:
                    viewAllAccounts();
                    break;
                case 6:
                    testMultiThreadOperation();
                    break;
                case 7:
                    System.out.println("退出系统，再见！");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    // 测试多线程并发操作
    private void testMultiThreadOperation() {
        String testAccountId = "TEST001";
        // 先创建测试账户（若不存在）
        if (!accounts.containsKey(testAccountId)) {
            createAccount(testAccountId, "测试用户", new BigDecimal("1000"));
        }

        // 线程1：存款100元，执行5次
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                deposit(testAccountId, new BigDecimal("100"));
                try {
                    Thread.sleep(100); // 模拟延迟
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        // 线程2：取款50元，执行5次
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                withdraw(testAccountId, new BigDecimal("50"));
                try {
                    Thread.sleep(100); // 模拟延迟
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
            System.out.println("\n多线程操作完成，最终账户信息：");
            checkBalance(testAccountId);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        BankSystem system = new BankSystem();
        system.showMenu();
    }
}