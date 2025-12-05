package text30;

import java.util.Objects;

public abstract class Employee {
    protected String employeeId; // 员工ID
    protected String name;       // 姓名
    protected double baseSalary; // 基础工资

    public Employee(String employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // 抽象方法：计算实际工资
    public abstract double calculateSalary();

    // 获取员工信息
    public String getEmployeeInfo() {
        return String.format("ID：%s，姓名：%s，基础工资：%.2f，实际工资：%.2f",
                employeeId, name, baseSalary, calculateSalary());
    }

    // 重写equals和hashCode（基于员工ID）
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(employeeId, employee.employeeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId);
    }

    // Getter方法（用于排序和统计）
    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
}