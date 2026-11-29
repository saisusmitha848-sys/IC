import java.sql.*;
import java.util.*;

public class App15 {
    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/college", "root", "root");

        LinkedHashSet<String> names = new LinkedHashSet<>();

       
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");

        while (rs.next()) {
            names.add(rs.getString("student_name"));
        }

       
        System.out.println("Student Names: " + names);

       
        System.out.println("Is Ravi present? " +
                           names.contains("Ravi"));

        
        names.add("Sita");
        System.out.println("After adding: " + names);

       
        names.remove("Sita");
        System.out.println("After removing: " + names);

       
        System.out.println("Total Students: " + names.size());

        
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO students VALUES (?, ?, ?)");

        ps.setInt(1, 6);
        ps.setString(2, "Kiran");
        ps.setString(3, "CSE");

        ps.executeUpdate();

        System.out.println("Student inserted successfully");

        con.close();
    }
}
