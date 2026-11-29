import java.sql.*;

class Employee {
    private int employeeId;
    private String employeeName;
    private String designation;
    private double salary;
    private String department;

    Employee(int employeeId, String employeeName, String designation, double salary, String department) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.designation = designation;
        this.salary = salary;
        this.department = department;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDesignation() {
        return designation;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}

class EmployeeDAO {

    public void insertEmployee(Employee e) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO employees VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDesignation());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getDepartment());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Employee inserted successfully");
            }

            con.close();
        }
        catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public void searchEmployee(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM employees WHERE employeeId=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Employee ID: " + rs.getInt("employeeId"));
                System.out.println("Employee Name: " + rs.getString("employeeName"));
                System.out.println("Designation: " + rs.getString("designation"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("Department: " + rs.getString("department"));
            }
            else {
                System.out.println("Employee not found");
            }

            con.close();
        }
        catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public void updateSalary(int id, double salary) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE employees SET salary=? WHERE employeeId=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Salary updated successfully");
            }
            else {
                System.out.println("Employee not found");
            }

            con.close();
        }
        catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public void updateSalary(int id, int percentage) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE employees SET salary=salary+(salary*?/100) WHERE employeeId=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, percentage);
            ps.setInt(2, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Salary increased by " + percentage + "%");
            }
            else {
                System.out.println("Employee not found");
            }

            con.close();
        }
        catch (Exception ex) {
            System.out.println(ex);
        }
    }
}

class DBConnection {
    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/registration_form";
        String username = "root";
        String pass = "Komala@2126";

        return DriverManager.getConnection(url, username, pass);
    }
}

public class App2 {
    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        Employee e1 = new Employee(101, "Komala", "Developer", 30000, "IT");
        Employee e2 = new Employee(102, "Rahul", "Manager", 50000, "HR");
        Employee e3 = new Employee(103, "Priya", "Tester", 25000, "IT");

        dao.insertEmployee(e1);
        dao.insertEmployee(e2);
        dao.insertEmployee(e3);

        System.out.println("\nSearch Employee:");
        dao.searchEmployee(101);

        System.out.println("\nUpdate Salary:");
        dao.updateSalary(101, 40000.0);

        System.out.println("\nIncrease Salary by Percentage:");
        dao.updateSalary(102, 10);

        System.out.println("\nUpdated Employee Details:");
        dao.searchEmployee(101);
        dao.searchEmployee(102);
    }
}
