package text30;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Company {
    private List<Employee> employees = new ArrayList<>();

    // 添加员工
    public void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {
            employees.add(employee);
            System.out.println("添加员工成功：" + employee.getName());
        } else {
            System.out.println("员工已存在：" + employee.getEmployeeId());
        }
    }

    // 删除员工（按ID）
    public void removeEmployee(String employeeId) {
        boolean removed = employees.removeIf(emp -> emp.getEmployeeId().equals(employeeId));
        if (removed) {
            System.out.println("删除员工成功：" + employeeId);
        } else {
            System.out.println("员工不存在：" + employeeId);
        }
    }

    // 计算所有员工总工资
    public double calculateTotalSalary() {
        return employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .sum();
    }

    // 按工资从低到高排序显示员工信息
    public void displayEmployeesBySalary() {
        List<Employee> sortedEmployees = new ArrayList<>(employees);
        Collections.sort(sortedEmployees, Comparator.comparingDouble(Employee::calculateSalary));

        System.out.println("\n===== 员工信息（按工资升序） =====");
        sortedEmployees.forEach(emp -> System.out.println(emp.getEmployeeInfo()));
    }

    // 找出工资最高的员工
    public Optional<Employee> findHighestSalaryEmployee() {
        return employees.stream()
                .max(Comparator.comparingDouble(Employee::calculateSalary));
    }

    // 找出工资最低的员工
    public Optional<Employee> findLowestSalaryEmployee() {
        return employees.stream()
                .min(Comparator.comparingDouble(Employee::calculateSalary));
    }

    // 显示统计信息
    public void displayStatistics() {
        System.out.println("\n===== 工资统计信息 =====");
        System.out.println("员工总数：" + employees.size());
        System.out.println("所有员工总工资：" + String.format("%.2f", calculateTotalSalary()));

        findHighestSalaryEmployee().ifPresent(emp ->
                System.out.println("工资最高员工：" + emp.getName() + "（工资：" + String.format("%.2f", emp.calculateSalary()) + "）"));

        findLowestSalaryEmployee().ifPresent(emp ->
                System.out.println("工资最低员工：" + emp.getName() + "（工资：" + String.format("%.2f", emp.calculateSalary()) + "）"));
    }

    // 主方法测试
    public static void main(String[] args) {
        Company company = new Company();

        // 添加不同类型员工
        company.addEmployee(new FullTimeEmployee("FT001", "张三", 8000, 2000));
        company.addEmployee(new FullTimeEmployee("FT002", "李四", 9000, 3000));
        company.addEmployee(new PartTimeEmployee("PT001", "王五", 50, 100));
        company.addEmployee(new SalesEmployee("S001", "赵六", 5000, 100000));

        // 显示排序后的员工信息
        company.displayEmployeesBySalary();

        // 显示统计信息
        company.displayStatistics();

        // 删除员工并再次显示
        company.removeEmployee("PT001");
        company.displayEmployeesBySalary();
    }
}