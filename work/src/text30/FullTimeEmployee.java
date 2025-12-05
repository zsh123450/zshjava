package text30;

public class FullTimeEmployee extends Employee {
    private double performanceBonus; // 绩效奖金

    public FullTimeEmployee(String employeeId, String name, double baseSalary, double performanceBonus) {
        super(employeeId, name, baseSalary);
        this.performanceBonus = performanceBonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + performanceBonus;
    }

    @Override
    public String getEmployeeInfo() {
        return super.getEmployeeInfo() + String.format("，绩效奖金：%.2f", performanceBonus);
    }
}