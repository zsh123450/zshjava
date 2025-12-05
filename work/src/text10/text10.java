package text10;

import java.lang.reflect.Method;
import text7.BankAccount; // 导入text7包下的BankAccount类

public class text10 {
    public static void main(String[] args) {
        try {
            // 1. 创建text7包下BankAccount类的实例（初始余额1000）
            BankAccount account = new BankAccount(1000);

            // 2. 获取BankAccount类的Class对象（通过实例或类名）
            Class<?> clazz = account.getClass(); // 或直接用BankAccount.class

            // 3. 获取deposit方法（参数类型为double）
            Method depositMethod = clazz.getMethod("deposit", double.class);

            // 4. 调用deposit方法，传入存款金额500
            depositMethod.invoke(account, 500);

            // 调用checkBalance方法查看余额
            Method checkBalanceMethod = clazz.getMethod("checkBalance");
            checkBalanceMethod.invoke(account);

            // 调用withdraw方法测试取款
            Method withdrawMethod = clazz.getMethod("withdraw", double.class);
            withdrawMethod.invoke(account, 300);
            checkBalanceMethod.invoke(account);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}