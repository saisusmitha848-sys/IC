import java.sql.*;
import java.util.Scanner;

class JDBC {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/student_1";
        String username = "root";
        String password = "admin@123";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database is connected");
            Scanner sc = new Scanner(System.in);
            String Query = "INSERT INTO student1 VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(Query);
            int a = sc.nextInt();
            String b = sc.next();
            int c = sc.nextInt();
            String d = sc.next();
            String e = sc.next();
            ps.setInt(1, a);
            ps.setString(2, b);
            ps.setInt(3, c);
            ps.setString(4, d);
            ps.setString(5, e);
            ps.executeUpdate();
            ResultSet rs = ps.executeQuery("SELECT * FROM students");

            System.out.println("\nStudent Details:");

            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " +
                        rs.getString(2) + " " +
                        rs.getInt(3) + " " +
                        rs.getString(4) + " " +
                        rs.getString(5));
            }

        } catch (Exception e) {
            System.out.println("Error" + e);
        }

    }
}