import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class App5 {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/products";
        String username = "root";
        String pass = "admin@123";

        try {
            Connection con = DriverManager.getConnection(url, username, pass);
            System.out.println("Database is connected");
            Scanner sc = new Scanner(System.in);
            String q1 = "INSERT INTO student_marks VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(q1);
             System.out.println("Enter mark ID:");
            int a = sc.nextInt();
            System.out.println("Enter student ID:");
            int b = sc.nextInt();
            System.out.println("Enter subject:");
            String c = sc.next();
            System.out.println("Enter marks:");
            int d = sc.nextInt();
             System.out.println("Enter result:");
            String e = sc.next();
            ps.setInt(1, a);
            ps.setInt(2, b);
            ps.setString(3, c);
            ps.setInt(4, d);
            ps.setString(5, e);
            ps.executeUpdate();
            System.out.println("Marks inserted successfully");
             String q2 = "SELECT * FROM student_marks";
            PreparedStatement ps2 = con.prepareStatement(q2);
            ResultSet rs = ps2.executeQuery();
            System.out.println("All Student Marks:");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("mark_id") + " " +
                    rs.getInt("student_id") + " " +
                    rs.getString("subject") + " " +
                    rs.getInt("marks") + " " +
                    rs.getString("result")
                );
            }

            System.out.println("Enter student ID to search:");
            int f = sc.nextInt();

            String q3 = "SELECT * FROM student_marks WHERE student_id=?";
            PreparedStatement ps3 = con.prepareStatement(q3);

            ps3.setInt(1, f);

            ResultSet rs2 = ps3.executeQuery();

            if (rs2.next()) {
                do {
                    System.out.println(
                        rs2.getInt("student_id") + " " +
                        rs2.getString("subject") + " " +
                        rs2.getInt("marks") + " " +
                        rs2.getString("result")
                    );
                } while (rs2.next());
            } else {
                System.out.println("Student ID does not exist");
            }

            String q4 = "SELECT * FROM student_marks WHERE marks > 80";
            PreparedStatement ps4 = con.prepareStatement(q4);

            ResultSet rs3 = ps4.executeQuery();

            System.out.println("Students who scored more than 80:");

            while (rs3.next()) {
                System.out.println(
                    rs3.getInt("student_id") + " " +
                    rs3.getString("subject") + " " +
                    rs3.getInt("marks")
                );
            }

            String q5 = "SELECT * FROM student_marks WHERE marks < 35";
            PreparedStatement ps5 = con.prepareStatement(q5);

            ResultSet rs4 = ps5.executeQuery();

            System.out.println("Failed Students:");

            while (rs4.next()) {
                System.out.println(
                    rs4.getInt("student_id") + " " +
                    rs4.getString("subject") + " " +
                    rs4.getInt("marks")
                );
            }

            System.out.println("Enter student ID to update marks:");
            int g = sc.nextInt();

            System.out.println("Enter new marks:");
            int h = sc.nextInt();

            String q6 = "UPDATE student_marks SET marks=? WHERE student_id=?";
            PreparedStatement ps6 = con.prepareStatement(q6);

            ps6.setInt(1, h);
            ps6.setInt(2, g);

            int count = ps6.executeUpdate();

            if (count > 0) {
                System.out.println("Marks updated successfully");
            } else {
                System.out.println("Student ID does not exist");
            }

            String q7 = "SELECT MAX(marks) FROM student_marks";
            PreparedStatement ps7 = con.prepareStatement(q7);

            ResultSet rs5 = ps7.executeQuery();

            if (rs5.next()) {
                System.out.println("Highest Marks: " + rs5.getInt(1));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}