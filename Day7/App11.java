import java.sql.*;
import java.util.*;

class Student{
    private int id,age;
    private String name,department;
    private double marks;
    Student(int id,String name,String dept,int age,double marks){
        this.id=id;this.name=name;department=dept;this.age=age;this.marks=marks;
    }
    public int getId(){return id;}
    public String getName(){return name;}
    public String getDepartment(){return department;}
    public double getMarks(){return marks;}
    public void setMarks(double marks){this.marks=marks;}
    public void display(){
        System.out.println(id+" "+name+" "+department+" "+age+" "+marks);
    }
}
public class App11 {
    static ArrayList<Student> list=new ArrayList<>();
    static Connection con;
    static void loadStudents()throws Exception{
        ResultSet rs=con.createStatement().executeQuery("SELECT * FROM students");
        while(rs.next()){
            list.add(new Student(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getInt(4),rs.getDouble(5)));
        }
    }
    static void displayAll(){
        for(Student s:list)s.display();
    }
    static void search(int id){
        for(Student s:list){
            if(s.getId()==id){s.display();return;}
        }
        System.out.println("Student not found");
    }
    static void department(String dept){
        for(Student s:list)
            if(s.getDepartment().equalsIgnoreCase(dept))s.display();
    }
    static void update(int id,double marks)throws Exception{
        PreparedStatement ps=con.prepareStatement("UPDATE students SET marks=? WHERE student_id=?");
        ps.setDouble(1,marks);ps.setInt(2,id);
        if(ps.executeUpdate()>0){
            for(Student s:list)if(s.getId()==id)s.setMarks(marks);
            System.out.println("Marks updated");
        }else System.out.println("Student not found");
    }
    static void delete(int id)throws Exception{
        PreparedStatement ps=con.prepareStatement("DELETE FROM students WHERE student_id=?");
        ps.setInt(1,id);
        if(ps.executeUpdate()>0){
            list.removeIf(s->s.getId()==id);
            System.out.println("Student deleted");
        }else System.out.println("Student not found");
    }
    public static void main(String[] args){
        try{
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/registration_form","root","Komala@2126");
            loadStudents();
            System.out.println("All Students:");
            displayAll();
            System.out.println("\nSearch Student:");
            search(101);
            System.out.println("\nCSE Students:");
            department("CSE");
            update(101,95);
            delete(102);
            System.out.println("Total Students: "+list.size());
            con.close();
        }catch(Exception e){System.out.println(e);}
    }
}
