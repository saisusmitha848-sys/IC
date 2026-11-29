import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class App6 {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/productss";
        String username = "root";
        String pass = "admin@123";

        try {
            Connection con = DriverManager.getConnection(url, username, pass);
            System.out.println("Database is connected");

            Scanner sc = new Scanner(System.in);

            String q1 = "SELECT * FROM employees";
            PreparedStatement ps1 = con.prepareStatement(q1);

            ResultSet rs = ps1.executeQuery();

            System.out.println("All Employee Details:");

            if (rs.next()) {
                System.out.println(
                    rs.getInt("employee_id") + " " +
                    rs.getString("employee_name") + " " +
                    rs.getString("department") + " " +
                    rs.getDouble("salary") + " " +
                    rs.getString("designation")
                );
            } else {
                System.out.println("No employees found");
            }

            System.out.println("Enter employee ID:");
            int a = sc.nextInt();

            System.out.println("Enter new salary:");
            double b = sc.nextDouble();

            String q2 = "UPDATE employees SET salary=? WHERE employee_id=?";
            PreparedStatement ps2 = con.prepareStatement(q2);

            ps2.setDouble(1, b);
            ps2.setInt(2, a);

            int count = ps2.executeUpdate();

            if (count > 0) {
                System.out.println("Salary updated successfully");

                String q3 = "SELECT * FROM employees WHERE employee_id=?";
                PreparedStatement ps3 = con.prepareStatement(q3);

                ps3.setInt(1, a);

                ResultSet rs2 = ps3.executeQuery();

                if (rs2.next()) {
                    System.out.println("Updated Employee Details:");

                    System.out.println(
                        rs2.getInt("employee_id") + " " +
                        rs2.getString("employee_name") + " " +
                        rs2.getString("department") + " " +
                        rs2.getDouble("salary") + " " +
                        rs2.getString("designation")
                    );
                }

            } else {
                System.out.println("Employee ID does not exist");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}