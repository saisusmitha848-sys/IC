import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class App4{
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/customersss";
        String username = "root";
        String pass = "admin@123";

        try {
            Connection con = DriverManager.getConnection(url, username, pass);
            System.out.println("Database is connected");

            Scanner sc = new Scanner(System.in);

            String q1 = "INSERT INTO customerss VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(q1);

            System.out.println("Enter customer ID:");
            int a = sc.nextInt();

            System.out.println("Enter customer name:");
            String b = sc.next();

            System.out.println("Enter email:");
            String c = sc.next();

            System.out.println("Enter phone number:");
            String d = sc.next();

            System.out.println("Enter city:");
            String e = sc.next();

            ps.setInt(1, a);
            ps.setString(2, b);
            ps.setString(3, c);
            ps.setString(4, d);
            ps.setString(5, e);
            ps.executeUpdate();
            System.out.println("Customer registered successfully");
            String q2 = "SELECT * FROM customerss";
            PreparedStatement ps2 = con.prepareStatement(q2);
            ResultSet rs = ps2.executeQuery();

            System.out.println("All Customers:");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("customer_id") + " " +
                    rs.getString("customer_name") + " " +
                    rs.getString("email") + " " +
                    rs.getString("phone") + " " +
                    rs.getString("city")
                );
            }

            System.out.println("Enter customer ID to search:");
            int f = sc.nextInt();

            String q3 = "SELECT * FROM customerss WHERE customer_id=?";
            PreparedStatement ps3 = con.prepareStatement(q3);

            ps3.setInt(1, f);

            ResultSet rs2 = ps3.executeQuery();

            if (rs2.next()) {
                System.out.println("Customer Name: " + rs2.getString("customer_name"));
                System.out.println("Email: " + rs2.getString("email"));
                System.out.println("Phone: " + rs2.getString("phone"));
                System.out.println("City: " + rs2.getString("city"));
            } else {
                System.out.println("Customer ID does not exist");
            }
            System.out.println("Enter phone number:");
            String phone = sc.next();

            String q4 = "SELECT * FROM customerss WHERE phone=?";
            PreparedStatement ps4 = con.prepareStatement(q4);

            ps4.setString(1, phone);

            ResultSet rs3 = ps4.executeQuery();

            if (rs3.next()) {
                System.out.println("Customer ID: " + rs3.getInt("customer_id"));
                System.out.println("Customer Name: " + rs3.getString("customer_name"));
                System.out.println("Email: " + rs3.getString("email"));
                System.out.println("City: " + rs3.getString("city"));
            } else {
                System.out.println("No customer found with this phone number");
            }

        
            System.out.println("Enter city:");
            String city = sc.next();

            String q5 = "SELECT * FROM customerss WHERE city=?";
            PreparedStatement ps5 = con.prepareStatement(q5);

            ps5.setString(1, city);

            ResultSet rs4 = ps5.executeQuery();

            if (rs4.next()) {
                do {
                    System.out.println(
                        rs4.getInt("customer_id") + " " +
                        rs4.getString("customer_name") + " " +
                        rs4.getString("phone") + " " +
                        rs4.getString("city")
                    );
                } while (rs4.next());
            } else {
                System.out.println("No customers found in this city");
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
