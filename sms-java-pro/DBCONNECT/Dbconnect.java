package DBCONNECT;
import java.sql.*;

public class Dbconnect {
    public static void DBC() throws Exception {
        
        String url = "jdbc:mysql://localhost:3306/student";
        String username = "root";
        String password = "admin@123";

        Connection con = DriverManager.getConnection(url,username,password);
        System.out.println("Connected ...");
    }
}

