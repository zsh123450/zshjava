package text30;

public class SalesEmployee extends Employee {
    private double salesAmount; // 销售额
    private static final double COMMISSION_RATE = 0.05; // 提成比例5%

    public SalesEmployee(String employeeId, String name, double baseSalary, double salesAmount) {
        super(employeeId, name, baseSalary);
        this.salesAmount = salesAmount;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + salesAmount * COMMISSION_RATE;
    }

    @Override
    public String getEmployeeInfo() {
        return super.getEmployeeInfo() + String.format("，销售额：%.2f，提成：%.2f",
                salesAmount, salesAmount * COMMISSION_RATE);
    }
}