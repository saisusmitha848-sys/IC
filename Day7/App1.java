import java.sql.*;

import java.sql.*;

public class App1 {
    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/student";
        String username = "root";
        String pass = "admin@123";

        Connection con = DriverManager.getConnection(url, username, pass);
        return con;
    }
}

class Student{
    private int studentId;
    private String studentName;
    private int age;
    private String department;
    private String email;

    Student(int studentId, String studentName, int age, String department, String email) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.department = department;
        this.email = email;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmail() {
        return email;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
class StudentDAO{
    public void insertStudent(Student s) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getDepartment());
            ps.setString(5, s.getEmail());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student inserted successfully");
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void displayStudents() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("Student ID: " + rs.getInt("studentId"));
                System.out.println("Student Name: " + rs.getString("studentName"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("-------------------------");
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }}

class Main {
    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        Student s1 = new Student(1, "Komala", 20, "AI&DS", "komala@gmail.com");
        Student s2 = new Student(2, "Rahul", 21, "CSE", "rahul@gmail.com");
        Student s3 = new Student(3, "Priya", 20, "ECE", "priya@gmail.com");

        dao.insertStudent(s1);
        dao.insertStudent(s2);
        dao.insertStudent(s3);

        System.out.println("\nStudent Details:");

        dao.displayStudents();
    }
}