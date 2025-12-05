package text7;

public class text7 {
    public static void main(String[] args) {
        // 创建银行账户，初始余额1000元
        BankAccount account = new BankAccount(1000);

        // 测试查看余额
        System.out.println("=== 初始余额 ===");
        account.checkBalance();

        // 测试存款
        System.out.println("\n=== 存款测试 ===");
        account.deposit(500);
        account.checkBalance();

        // 测试取款
        System.out.println("\n=== 取款测试 ===");
        account.withdraw(200);
        account.checkBalance();

        // 测试取款超过余额
        System.out.println("\n=== 测试取款超过余额 ===");
        account.withdraw(2000);
        account.checkBalance();

        // 测试非法金额
        System.out.println("\n=== 测试非法金额 ===");
        account.deposit(-100);
        account.withdraw(-50);

        // 最终余额
        System.out.println("\n=== 最终余额 ===");
        account.checkBalance();
    }
}
