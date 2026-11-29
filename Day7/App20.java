import java.sql.*;
import java.util.*;

class Student {
    private int id, age;
    private String name, department;

    Student(int id, String name, String department, int age) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.age = age;
    }

    int getId() { return id; }
    String getName() { return name; }
    String getDepartment() { return department; }

    public String toString() {
        return id + " | " + name + " | " + department + " | " + age;
    }
}

class StudentMarks {
    private int markId, studentId, marks;
    private String subject;

    StudentMarks(int markId, int studentId, String subject, int marks) {
        this.markId = markId;
        this.studentId = studentId;
        this.subject = subject;
        this.marks = marks;
    }

    int getMarkId() { return markId; }
    int getStudentId() { return studentId; }
    int getMarks() { return marks; }
    String getSubject() { return subject; }

    void setMarks(int marks) { this.marks = marks; }

    public String toString() {
        return studentId + " | " + subject + " | " + marks;
    }
}

public class App20 {
    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASS = "admin@123";

    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<StudentMarks> allMarks = new ArrayList<>();
    static HashSet<String> departments = new HashSet<>();
    static HashMap<Integer, String> studentMap = new HashMap<>();
    static TreeSet<Integer> uniqueMarks = new TreeSet<>();

    static Connection con;

    static void loadData() throws SQLException {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");

        while (rs.next()) {
            Student s = new Student(rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"), rs.getInt("age"));

            students.add(s);
            departments.add(s.getDepartment());
            studentMap.put(s.getId(), s.getName());
        }

        rs = st.executeQuery("SELECT * FROM marks");
        while (rs.next()) {
            StudentMarks m = new StudentMarks(rs.getInt("mark_id"),
                    rs.getInt("student_id"), rs.getString("subject"),
                    rs.getInt("marks"));

            allMarks.add(m);
            uniqueMarks.add(m.getMarks());
        }
    }

    static void updateMarks(int markId, int newMarks) throws SQLException {
        PreparedStatement ps = con.prepareStatement(
                "UPDATE marks SET marks=? WHERE mark_id=?");
        ps.setInt(1, newMarks);
        ps.setInt(2, markId);

        if (ps.executeUpdate() > 0) {
            for (StudentMarks m : allMarks) {
                if (m.getMarkId() == markId) {
                    m.setMarks(newMarks);
                    break;
                }
            }

            uniqueMarks.clear();
            for (StudentMarks m : allMarks)
                uniqueMarks.add(m.getMarks());

            System.out.println("Marks updated.");
        }
    }

    static void deleteStudent(int id) throws SQLException {
        PreparedStatement ps = con.prepareStatement(
                "DELETE FROM marks WHERE student_id=?");
        ps.setInt(1, id);
        ps.executeUpdate();

        ps = con.prepareStatement("DELETE FROM students WHERE student_id=?");
        ps.setInt(1, id);

        if (ps.executeUpdate() > 0) {
            students.removeIf(s -> s.getId() == id);
            studentMap.remove(id);
            allMarks.removeIf(m -> m.getStudentId() == id);

            departments.clear();
            for (Student s : students)
                departments.add(s.getDepartment());

            uniqueMarks.clear();
            for (StudentMarks m : allMarks)
                uniqueMarks.add(m.getMarks());

            System.out.println("Student deleted.");
        }
    }

    static void report() {
        System.out.println("\n--- All Students ---");
        for (Student s : students)
            System.out.println(s);

        System.out.println("\n--- Student Search (ID 1) ---");
        System.out.println(studentMap.get(1));

        System.out.println("\n--- Unique Departments ---");
        System.out.println(departments);

        System.out.println("\n--- Unique Marks (Ascending) ---");
        System.out.println(uniqueMarks);

        int total = 0;
        for (StudentMarks m : allMarks)
            total += m.getMarks();

        if (!allMarks.isEmpty())
            System.out.println("Average Marks: " +
                    (double) total / allMarks.size());

        System.out.println("\n--- Students Scoring Above 80 ---");
        for (StudentMarks m : allMarks) {
            if (m.getMarks() > 80)
                System.out.println(studentMap.get(m.getStudentId()) +
                        " - " + m.getSubject() + ": " + m.getMarks());
        }

        System.out.println("\n--- Complete Marks Report ---");
        for (StudentMarks m : allMarks)
            System.out.println(studentMap.get(m.getStudentId()) + " | " + m);
    }

    public static void main(String[] args) {
        try {
            con = DriverManager.getConnection(URL, USER, PASS);
            loadData();

            report();

            updateMarks(102, 88);  // Update mark_id 102 to 88
            deleteStudent(3);       // Delete student ID 3

            System.out.println("\n--- Final Academic Report ---");
            report();

            con.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
