import java.sql.*;
import java.util.*;

class Employee{
    private int id;
    private String name,department;
    private double salary;
    Employee(int id,String name,String dept,double salary){
        this.id=id;this.name=name;department=dept;this.salary=salary;
    }
    public int getId(){return id;}
    public String getName(){return name;}
    public String getDepartment(){return department;}
    public double getSalary(){return salary;}
    public void setSalary(double salary){this.salary=salary;}
    public void display(){
        System.out.println(id+" "+name+" "+department+" "+salary);
    }
}
public class App12 {
    static HashMap<Integer,Employee> map=new HashMap<>();
    static Connection con;
    static void loadEmployees()throws Exception{
        ResultSet rs=con.createStatement().executeQuery("SELECT * FROM employees");
        while(rs.next()){
            Employee e=new Employee(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDouble(4));
            map.put(e.getId(),e);
        }
    }
    static void displayAll(){
        for(Map.Entry<Integer,Employee> entry:map.entrySet())
            entry.getValue().display();
    }
    static void search(int id){
        Employee e=map.get(id);
        if(e!=null)e.display();
        else System.out.println("Employee not found");
    }
    static void check(int id){
        System.out.println(map.containsKey(id)?"Employee exists":"Employee not found");
    }
    static void updateSalary(int id,double salary)throws Exception{
        PreparedStatement ps=con.prepareStatement("UPDATE employees SET salary=? WHERE employee_id=?");
        ps.setDouble(1,salary);ps.setInt(2,id);
        if(ps.executeUpdate()>0){
            map.get(id).setSalary(salary);
            System.out.println("Salary updated");
        }else System.out.println("Employee not found");
    }
    static void delete(int id)throws Exception{
        PreparedStatement ps=con.prepareStatement("DELETE FROM employees WHERE employee_id=?");
        ps.setInt(1,id);
        if(ps.executeUpdate()>0){
            map.remove(id);
            System.out.println("Employee deleted");
        }else System.out.println("Employee not found");
    }
    static void department(String dept){
        for(Employee e:map.values())
            if(e.getDepartment().equalsIgnoreCase(dept))e.display();
    }
    public static void main(String[] args){
        try{
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/registration_form","root","Komala@2126");
            loadEmployees();
            System.out.println("All Employees:");
            displayAll();
            System.out.println("Search Employee:");
            search(101);
            check(101);
            updateSalary(101,50000);
            System.out.println("CSE Department Employees:");
            department("CSE");
            delete(102);
            con.close();
        }catch(Exception e){System.out.println(e);}
    }
}
