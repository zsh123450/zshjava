package text32;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

// 实现Serializable接口支持序列化
public class BankAccount implements Serializable {
    private String accountId;   // 账户ID
    private String username;    // 用户名
    private BigDecimal balance; // 余额（使用BigDecimal避免精度问题）

    public BankAccount(String accountId, String username, BigDecimal balance) {
        this.accountId = accountId;
        this.username = username;
        this.balance = balance;
    }

    // 存款（同步方法保证线程安全）
    public synchronized void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0) {
            balance = balance.add(amount);
            System.out.println(username + " 存款成功，金额：" + amount + "，当前余额：" + balance);
        } else {
            System.out.println("存款金额必须大于0！");
        }
    }

    // 取款（同步方法保证线程安全）
    public synchronized boolean withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) > 0 && balance.compareTo(amount) >= 0) {
            balance = balance.subtract(amount);
            System.out.println(username + " 取款成功，金额：" + amount + "，当前余额：" + balance);
            return true;
        } else if (balance.compareTo(amount) < 0) {
            System.out.println(username + " 取款失败，余额不足！");
            return false;
        } else {
            System.out.println("取款金额必须大于0！");
            return false;
        }
    }

    // 查询余额
    public synchronized BigDecimal getBalance() {
        return balance;
    }

    // Getter方法
    public String getAccountId() {
        return accountId;
    }

    public String getUsername() {
        return username;
    }

    @Override
    public String toString() {
        return String.format("账户ID：%s，用户名：%s，余额：%.2f",
                accountId, username, balance);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount that = (BankAccount) o;
        return Objects.equals(accountId, that.accountId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountId);
    }
}