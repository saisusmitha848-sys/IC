import java.sql.*;

class StudentResult{
    private int resultId,studentId,marks;
    private String studentName,subject,result;
    StudentResult(int r,int id,String n,String s,int m,String res){
        resultId=r;studentId=id;studentName=n;subject=s;marks=m;result=res;
    }
    public int getResultId(){return resultId;}
    public int getStudentId(){return studentId;}
    public String getStudentName(){return studentName;}
    public String getSubject(){return subject;}
    public int getMarks(){return marks;}
    public String getResult(){return result;}
}
abstract class ResultOperations{
    abstract void insert(StudentResult s)throws Exception;
    abstract void retrieve(int id)throws Exception;
    abstract void update(int id,int marks)throws Exception;
}
class ResultDAO extends ResultOperations{
    Connection con;
    ResultDAO(Connection con){this.con=con;}
    void insert(StudentResult s)throws Exception{
        PreparedStatement ps=con.prepareStatement("INSERT INTO exam_results VALUES(?,?,?,?,?,?)");
        ps.setInt(1,s.getResultId());ps.setInt(2,s.getStudentId());
        ps.setString(3,s.getStudentName());ps.setString(4,s.getSubject());
        ps.setInt(5,s.getMarks());ps.setString(6,s.getResult());ps.executeUpdate();
        System.out.println("Result inserted");
    }
    void retrieve(int id)throws Exception{
        PreparedStatement ps=con.prepareStatement("SELECT * FROM exam_results WHERE studentId=?");
        ps.setInt(1,id);ResultSet rs=ps.executeQuery();
        while(rs.next())System.out.println(rs.getInt(1)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getInt(5)+" "+rs.getString(6));
    }
    void update(int id,int marks)throws Exception{
        PreparedStatement ps=con.prepareStatement("UPDATE exam_results SET marks=?,result=? WHERE resultId=?");
        ps.setInt(1,marks);ps.setString(2,marks>=35?"Pass":"Fail");ps.setInt(3,id);
        System.out.println(ps.executeUpdate()>0?"Marks updated":"Record not found");
    }
    void above80()throws Exception{
        ResultSet rs=con.createStatement().executeQuery("SELECT * FROM exam_results WHERE marks>80");
        while(rs.next())System.out.println(rs.getString("studentName")+" "+rs.getInt("marks"));
    }
    void statistics()throws Exception{
        ResultSet rs=con.createStatement().executeQuery("SELECT AVG(marks),MAX(marks) FROM exam_results");
        if(rs.next())System.out.println("Average: "+rs.getDouble(1)+" Highest: "+rs.getInt(2));
    }
}
public class App9 {
    public static void main(String[] args){
        try{
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/registration_form","root","Komala@2126");
            ResultDAO dao=new ResultDAO(con);
            StudentResult s1=new StudentResult(1,101,"Ravi","Java",90,"Pass");
            StudentResult s2=new StudentResult(2,102,"Arun","Python",75,"Pass");
            dao.insert(s1);dao.insert(s2);
            System.out.println("Student marks:");
            dao.retrieve(101);
            dao.update(1,95);
            System.out.println("Students above 80:");
            dao.above80();
            dao.statistics();
            con.close();
        }catch(Exception e){System.out.println(e);}
    }
}
