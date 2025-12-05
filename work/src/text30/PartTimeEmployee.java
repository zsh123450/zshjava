package text30;

public class PartTimeEmployee extends Employee {
    private double hourlyWage; // 时薪
    private int workHours;     // 工作小时数

    public PartTimeEmployee(String employeeId, String name, double hourlyWage, int workHours) {
        // 兼职员工基础工资为0，实际工资=时薪×小时数
        super(employeeId, name, 0);
        this.hourlyWage = hourlyWage;
        this.workHours = workHours;
    }

    @Override
    public double calculateSalary() {
        return hourlyWage * workHours;
    }

    @Override
    public String getEmployeeInfo() {
        return String.format("ID：%s，姓名：%s，时薪：%.2f，工作小时：%d，实际工资：%.2f",
                employeeId, name, hourlyWage, workHours, calculateSalary());
    }
}