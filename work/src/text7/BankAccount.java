package text7;

public class BankAccount {
    private double balance;  // 余额

    // 构造函数
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    // 存款方法
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("存款成功！存款金额：" + amount);
        } else {
            System.out.println("存款金额必须大于0！");
        }
    }

    // 取款方法
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("取款失败！余额不足。当前余额：" + balance);
        } else if (amount <= 0) {
            System.out.println("取款金额必须大于0！");
        } else {
            balance -= amount;
            System.out.println("取款成功！取款金额：" + amount);
        }
    }

    // 查看余额方法
    public void checkBalance() {
        System.out.println("当前余额：" + balance);
    }
}
