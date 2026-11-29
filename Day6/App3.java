import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class App3 {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/products";
        String username = "root";
        String pass = "admin@123";

        try {
            Connection con = DriverManager.getConnection(url, username, pass);
            System.out.println("Database is connected");
            Scanner sc = new Scanner(System.in);
            String q1 = "INSERT INTO product1 VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(q1);
             int a = sc.nextInt();
            String b = sc.next();
            String c = sc.next();
            double d = sc.nextDouble();
            int e = sc.nextInt();
            ps.setInt(1, a);
            ps.setString(2, b);
            ps.setString(3, c);
            ps.setDouble(4, d);
            ps.setInt(5, e);
            ps.executeUpdate();
            System.out.println("Product inserted successfully");
            String q2 = "SELECT * FROM product";
            PreparedStatement ps2 = con.prepareStatement(q2);
            ResultSet rs = ps2.executeQuery();

            System.out.println("All Products:");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("product_id") + " " +
                    rs.getString("product_name") + " " +
                    rs.getString("category") + " " +
                    rs.getDouble("price") + " " +
                    rs.getInt("stock_quantity")
                );
            }
            System.out.println("Enter product ID to search:");
            int f = sc.nextInt();

            String q3 = "SELECT * FROM product1 WHERE product_id=?";
            PreparedStatement ps3 = con.prepareStatement(q3);
            ps3.setInt(1, f);

            ResultSet rs2 = ps3.executeQuery();

            if (rs2.next()) {
                System.out.println("Product Name: " + rs2.getString("product_name"));
                System.out.println("Category: " + rs2.getString("category"));
                System.out.println("Price: " + rs2.getDouble("price"));
                System.out.println("Stock: " + rs2.getInt("stock_quantity"));
            } else {
                System.out.println("Product ID does not exist");
            }
            String category = sc.next();

            String q4 = "SELECT * FROM product1 WHERE category=?";
            PreparedStatement ps4 = con.prepareStatement(q4);
            ps4.setString(1, category);

            ResultSet rs3 = ps4.executeQuery();

            while (rs3.next()) {
                System.out.println(
                    rs3.getInt("product_id") + " " +
                    rs3.getString("product_name") + " " +
                    rs3.getDouble("price")
                );
            }

        
            String q5 = "SELECT * FROM product1 WHERE stock_quantity < 10";
            PreparedStatement ps5 = con.prepareStatement(q5);

            ResultSet rs4 = ps5.executeQuery();

            System.out.println("Products with stock below 10:");

            while (rs4.next()) {
                System.out.println(
                    rs4.getString("product_name") + " " +
                    rs4.getInt("stock_quantity")
                );
            }

    
            String q6 = "SELECT COUNT(*) FROM product1";
            PreparedStatement ps6 = con.prepareStatement(q6);

            ResultSet rs5 = ps6.executeQuery();

            if (rs5.next()) {
                System.out.println("Total Products: " + rs5.getInt(1));
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}