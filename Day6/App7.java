import java.sql.*;
import java.util.Scanner;

class App7 {
    public static void main(String[] args) {
        //url
        String url = "jdbc:mysql://localhost:3306/student";
        //username
        String username = "root";
        //password
        String password = "admin@123";

        try {
            //establish connection
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database Connected!!!!");

            Statement st = con.createStatement();

            st.executeUpdate("CREATE TABLE IF NOT EXISTS students " +
                    "(id INT PRIMARY KEY, name VARCHAR(50), dept VARCHAR(20), age INT)");

            String insert = "INSERT IGNORE INTO students VALUES " +
                    "(101,'Ravi','CSE',20),(102,'Sita','ECE',21)," +
                    "(103,'Sandy','EEE',21),(104,'Arun','CSE',22)," +
                    "(105,'Priya','IT',20),(106,'Kiran','ECE',21)," +
                    "(107,'Meena','EEE',22),(108,'Rahul','CSE',20)," +
                    "(109,'Anu','IT',21),(110,'Rani','ECE',22)";

            st.executeUpdate(insert);

           
            ResultSet rs = st.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                        " " + rs.getString(3) + " " + rs.getInt(4));
            }

           
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter Student ID to delete: ");
            int id = sc.nextInt();

         
            String query = "DELETE FROM students WHERE id = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0)
                System.out.println("Student deleted successfully");
            else
                System.out.println("No record was deleted");

            
            rs = st.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                        " " + rs.getString(3) + " " + rs.getInt(4));
            }

            con.close();
        }
        catch (Exception e) {
            System.out.println("Errorrrr!!!!");
        }
    }
}