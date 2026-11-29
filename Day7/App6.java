import java.sql.*;

class DBConnection{
public static Connection getConnection()throws Exception{
return DriverManager.getConnection("jdbc:mysql://localhost:3306/registration_form","root","admin@123");
}}
class Person{
private String name;
Person(String name){this.name=name;}
public String getName(){return name;}
public void displayDetails(){System.out.println("Name: "+name);}
}
class Patient extends Person{
private int id,age;
private String disease,doctorName;
private double fee;
Patient(int id,String name,int age,String disease,String doctor,double fee){
super(name);this.id=id;this.age=age;this.disease=disease;this.doctorName=doctor;this.fee=fee;
}
public int getId(){return id;}
public String getDisease(){return disease;}
public String getDoctorName(){return doctorName;}
public double getFee(){return fee;}
@Override
public void displayDetails(){
System.out.println(id+" "+getName()+" "+age+" "+disease+" "+doctorName+" "+fee);
}
}
class Doctor extends Person{
Doctor(String name){super(name);}
@Override
public void displayDetails(){System.out.println("Doctor: "+getName());}
}
class PatientDAO{
public void addPatient(Patient p){
try{
Connection c=DBConnection.getConnection();
PreparedStatement ps=c.prepareStatement("INSERT INTO patients VALUES(?,?,?,?,?,?)");
ps.setInt(1,p.getId());ps.setString(2,p.getName());ps.setInt(3,20);
ps.setString(4,p.getDisease());ps.setString(5,p.getDoctorName());ps.setDouble(6,p.getFee());
ps.executeUpdate();System.out.println("Patient Registered");c.close();
}catch(Exception e){System.out.println(e);}
}
public void viewPatients(int id){
try{
Connection c=DBConnection.getConnection();
PreparedStatement ps=c.prepareStatement(id==0?"SELECT * FROM patients":"SELECT * FROM patients WHERE patientId=?");
if(id!=0)ps.setInt(1,id);
ResultSet r=ps.executeQuery();
while(r.next())System.out.println(r.getInt(1)+" "+r.getString(2)+" "+r.getInt(3)+" "+r.getString(4)+" "+r.getString(5)+" "+r.getDouble(6));
c.close();
}catch(Exception e){System.out.println(e);}
}
public void updateDoctor(int id,String doctor){
try{
Connection c=DBConnection.getConnection();
PreparedStatement ps=c.prepareStatement("UPDATE patients SET doctorName=? WHERE patientId=?");
ps.setString(1,doctor);ps.setInt(2,id);
System.out.println(ps.executeUpdate()>0?"Doctor Updated":"Patient Not Found");c.close();
}catch(Exception e){System.out.println(e);}
}
public void deletePatient(int id){
try{
Connection c=DBConnection.getConnection();
PreparedStatement ps=c.prepareStatement("DELETE FROM patients WHERE patientId=?");
ps.setInt(1,id);
System.out.println(ps.executeUpdate()>0?"Patient Deleted":"Patient Not Found");c.close();
}catch(Exception e){System.out.println(e);}
}
}
public class App6 {
public static void main(String[] args){
PatientDAO dao=new PatientDAO();
Patient p1=new Patient(101,"Komala",20,"Fever","Dr.Rahul",500);
Patient p2=new Patient(102,"Priya",22,"Cold","Dr.Ravi",300);
dao.addPatient(p1);
dao.addPatient(p2);
System.out.println("All Patients:");
dao.viewPatients(0);
System.out.println("Search Patient:");
dao.viewPatients(101);
System.out.println("Update Doctor:");
dao.updateDoctor(101,"Dr.Suresh");
System.out.println("Updated Patients:");
dao.viewPatients(101);
System.out.println("Delete Patient:");
dao.deletePatient(102);
}
}
