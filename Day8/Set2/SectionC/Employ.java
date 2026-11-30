class Employ {
    private int employeeId;
    private String employeeName;
    private double salary;
    Employ(int id, String name, double salary) {
        this.employeeId = id;
        this.employeeName = name;
        this.salary = salary;
    }
    public int getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(int id) {
        this.employeeId = id;
    }
    public String getEmployeeName() {
        return employeeName;
    }
    public void setEmployeeName(String name) {
        this.employeeName = name;
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Salary: " + salary);
    }
    public static void main(String[] args) {
        Employ e = new Employ(101, "Sai", 30000);
        e.displayDetails();
    }
}