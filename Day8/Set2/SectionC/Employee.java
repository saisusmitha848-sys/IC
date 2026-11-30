class Employee {
    int employeeId;
    String employeeName;
    double basicSalary;
    Employee(int id, String name, double salary) {
        employeeId = id;
        employeeName = name;
        basicSalary = salary;
    }
    double calculateSalary() {
        return basicSalary;
    }
}
class Developer extends Employee {
    Developer(int id, String name, double salary) {
        super(id, name, salary);
    }
    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 10 / 100);
    }
    public static void main(String[] args) {
        Developer d = new Developer(101, "Sai", 30000);

        System.out.println("Employee ID: " + d.employeeId);
        System.out.println("Employee Name: " + d.employeeName);
        System.out.println("Final Salary: " + d.calculateSalary());
    }
}
