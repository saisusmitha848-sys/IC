import java.sql.*;
import java.util.*;

public class App13 {
    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/shop", "root", "admin@123");

        HashSet<String> categories = new HashSet<>();

       
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");

        while (rs.next()) {
            categories.add(rs.getString("category"));
        }

        
        System.out.println("Unique Categories: " + categories);

       
        System.out.println("Electronics exists: " +
                           categories.contains("Electronics"));

       
        categories.add("Fashion");
        System.out.println("After adding: " + categories);

        
        categories.remove("Fashion");
        System.out.println("After removing: " + categories);

       
        System.out.println("Total Categories: " + categories.size());

       
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO products VALUES (?, ?, ?, ?)");

        ps.setInt(1, 101);
        ps.setString(2, "Laptop");
        ps.setString(3, "Electronics");
        ps.setDouble(4, 50000);

        ps.executeUpdate();

        System.out.println("Product inserted successfully");

        con.close();
    }
}
