import java.sql.*;
import java.util.*;

public class App17 {
    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/company", "root", "admin@123");

        TreeMap<Integer, Double> map = new TreeMap<>();

       
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM employees");

        while (rs.next()) {
            map.put(rs.getInt("employee_id"),
                    rs.getDouble("salary"));
        }

       
        System.out.println("Employee Salaries: " + map);

        
        int id = 2;
        System.out.println("Employee Salary: " + map.get(id));

       
        double max = Collections.max(map.values());
        double min = Collections.min(map.values());

        System.out.println("Highest Salary: " + max);
        System.out.println("Lowest Salary: " + min);


        double total = 0;
        for (double salary : map.values())
            total += salary;

        double average = total / map.size();
        System.out.println("Average Salary: " + average);

        
        System.out.println("Employees earning above 50000:");
        for (Map.Entry<Integer, Double> e : map.entrySet()) {
            if (e.getValue() > 50000)
                System.out.println(e.getKey() + " " + e.getValue());
        }

       
        int updateId = 2;
        double newSalary = 60000;

        PreparedStatement ps = con.prepareStatement(
            "UPDATE employees SET salary=? WHERE employee_id=?");

        ps.setDouble(1, newSalary);
        ps.setInt(2, updateId);
        ps.executeUpdate();

        map.put(updateId, newSalary);

       
        System.out.println("Final Employee Salaries:");
        for (Map.Entry<Integer, Double> e : map.entrySet())
            System.out.println(e.getKey() + " " + e.getValue());

        con.close();
    }
}
