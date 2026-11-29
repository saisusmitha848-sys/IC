import java.sql.*;

class Department{
    private int id;
    private String name;
    Department(int id,String name){this.id=id;this.name=name;}
    public int getId(){return id;}
    public String getName(){return name;}
}
class Employee{
    private int id;
    private String name;
    private double salary;
    private Department dept;
    Employee(int id,String name,double salary,Department dept){
        this.id=id;this.name=name;this.salary=salary;this.dept=dept;
    }
    public int getId(){return id;}
    public String getName(){return name;}
    public double getSalary(){return salary;}
    public Department getDept(){return dept;}
    public double calculateBonus(){return salary*0.05;}
}
class Developer extends Employee{
    Developer(int i,String n,double s,Department d){super(i,n,s,d);}
    public double calculateBonus(){return getSalary()*0.15;}
}
class Tester extends Employee{
    Tester(int i,String n,double s,Department d){super(i,n,s,d);}
    public double calculateBonus(){return getSalary()*0.10;}
}
class Manager extends Employee{
    Manager(int i,String n,double s,Department d){super(i,n,s,d);}
    public double calculateBonus(){return getSalary()*0.20;}
}
class EmployeeDAO{
    Connection con;
    EmployeeDAO(Connection con){this.con=con;}
    void addDepartment(Department d)throws Exception{
        PreparedStatement ps=con.prepareStatement("INSERT INTO departments VALUES(?,?)");
        ps.setInt(1,d.getId());ps.setString(2,d.getName());ps.executeUpdate();
    }
    void addEmployee(Employee e,String type)throws Exception{
        PreparedStatement ps=con.prepareStatement("INSERT INTO employees VALUES(?,?,?,?,?)");
        ps.setInt(1,e.getId());ps.setString(2,e.getName());ps.setDouble(3,e.getSalary());
        ps.setInt(4,e.getDept().getId());ps.setString(5,type);ps.executeUpdate();
    }
    void search(int id)throws Exception{
        PreparedStatement ps=con.prepareStatement("SELECT * FROM employees WHERE employee_id=?");
        ps.setInt(1,id);ResultSet rs=ps.executeQuery();
        if(rs.next())System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getDouble(3));
        else System.out.println("Employee not found");
    }
    void display()throws Exception{
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery("SELECT e.employee_name,d.department_name FROM employees e JOIN departments d ON e.department_id=d.department_id");
        while(rs.next())System.out.println(rs.getString(1)+" "+rs.getString(2));
    }
}
public class App8 {
    public static void main(String[] args){
        try{
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/registration_form","root","Komala@2126");
            EmployeeDAO dao=new EmployeeDAO(con);
            Department d1=new Department(1,"Development");
            Department d2=new Department(2,"Testing");
            Department d3=new Department(3,"Management");
            dao.addDepartment(d1);dao.addDepartment(d2);dao.addDepartment(d3);
            Employee e1=new Developer(101,"Ravi",40000,d1);
            Employee e2=new Tester(102,"Arun",30000,d2);
            Employee e3=new Manager(103,"Kiran",60000,d3);
            dao.addEmployee(e1,"Developer");dao.addEmployee(e2,"Tester");dao.addEmployee(e3,"Manager");
            System.out.println("Employees with Departments:");
            dao.display();
            System.out.println("Search Employee:");
            dao.search(101);
            System.out.println("Employee Bonuses:");
            Employee[] arr={e1,e2,e3};
            for(Employee e:arr)System.out.println(e.getName()+" "+e.calculateBonus());
            con.close();
        }catch(Exception e){System.out.println(e);}
    }
}