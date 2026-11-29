import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class App2{
    public static void main(String[] args){
        String url="jdbc:mysql://localhost:3306/employees1";
        String username="root";
        String pass="admin@123";
        try{
            Connection con=DriverManager.getConnection(url,username,pass);
            System.out.println("Database is connected");
            Scanner sc=new Scanner(System.in);
            String Query="INSERT INTO emp_1 VALUES(?,?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(Query);
            int a=sc.nextInt();
            String  b=sc.next();
            String c=sc.next();
            double d=sc.nextDouble();
            String e=sc.next();
            ps.setInt(1,a);
            ps.setString(2,b);
           ps.setString(3,c);
           ps.setDouble(4,d);
           ps.setString(5,e);
           ps.executeUpdate();
            ResultSet rs = ps.executeQuery("SELECT * FROM students");
            ResultSet rs1 = ps.executeQuery("SELECT * FROM students where employee_id=?");
            int f=sc.nextInt();
            ps.setInt(1,f);
              ps.executeUpdate();
              ResultSet rs2 = ps.executeQuery("SELECT Designation, employee_name,salary FROM students");
              System.out.println("Enter employee id to search:");
int g= sc.nextInt();

String q2 = "SELECT * FROM employees WHERE employee_id=?";
PreparedStatement ps2 = con.prepareStatement(q2);

ps2.setInt(1, g);

ResultSet rs3 = ps2.executeQuery();

if (rs2.next()) {
    System.out.println("Employee ID: " + rs2.getInt("employee_id"));
    System.out.println("Employee Name: " + rs2.getString("employee_name"));
    System.out.println("Salary: " + rs2.getDouble("salary"));
} else {
    System.out.println("Employee ID does not exist");
}
                


    }
    catch(Exception e){
            System.out.println("Error");
        }
    
}
}