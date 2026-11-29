import java.sql.*;

class DBConnection{
public static Connection getConnection()throws Exception{
return DriverManager.getConnection("jdbc:mysql://localhost:3306/registration_form","root","admin@123");
}}
abstract class LibraryMember{
int id;String name;
LibraryMember(int id,String name){this.id=id;this.name=name;}
abstract int calculateBorrowLimit();
}
class StudentMember extends LibraryMember{
StudentMember(int id,String name){super(id,name);}
int calculateBorrowLimit(){return 3;}
}
class FacultyMember extends LibraryMember{
FacultyMember(int id,String name){super(id,name);}
int calculateBorrowLimit(){return 5;}
}
class Book{
private int id,copies;
private String name,author;
Book(int id,String name,String author,int copies){
this.id=id;this.name=name;this.author=author;this.copies=copies;
}
public int getId(){return id;}
public String getName(){return name;}
public String getAuthor(){return author;}
public int getCopies(){return copies;}
}
class LibraryDAO{
public void addBook(Book b){
try{
Connection c=DBConnection.getConnection();
PreparedStatement p=c.prepareStatement("INSERT INTO books VALUES(?,?,?,?)");
p.setInt(1,b.getId());p.setString(2,b.getName());p.setString(3,b.getAuthor());p.setInt(4,b.getCopies());
p.executeUpdate();System.out.println("Book Added");c.close();
}catch(Exception e){System.out.println(e);}
}
public void viewBooks(String query,int id){
try{
Connection c=DBConnection.getConnection();
PreparedStatement p=c.prepareStatement(query);
if(id!=0)p.setInt(1,id);
ResultSet r=p.executeQuery();
while(r.next())System.out.println(r.getInt(1)+" "+r.getString(2)+" "+r.getString(3)+" "+r.getInt(4));
c.close();
}catch(Exception e){System.out.println(e);}
}
public void registerMember(LibraryMember m){
try{
Connection c=DBConnection.getConnection();
PreparedStatement p=c.prepareStatement("INSERT INTO members VALUES(?,?,?)");
p.setInt(1,m.id);p.setString(2,m.name);
p.setString(3,m instanceof StudentMember?"Student":"Faculty");
p.executeUpdate();System.out.println("Borrow Limit: "+m.calculateBorrowLimit());
c.close();
}catch(Exception e){System.out.println(e);}
}
public void issueBook(int id,int change){
try{
Connection c=DBConnection.getConnection();
PreparedStatement p=c.prepareStatement("UPDATE books SET availableCopies=availableCopies+? WHERE bookId=? AND availableCopies+?>=0");
p.setInt(1,change);p.setInt(2,id);p.setInt(3,change);
int n=p.executeUpdate();
System.out.println(n>0?(change<0?"Book Issued":"Book Returned"):"Book Not Available");
c.close();
}catch(Exception e){System.out.println(e);}
}
}
public class App5 {
public static void main(String[] args){
LibraryDAO dao=new LibraryDAO();
dao.addBook(new Book(101,"Java","James",10));
dao.addBook(new Book(102,"Python","Guido",5));
dao.addBook(new Book(103,"SQL","John",8));
System.out.println("All Books:");
dao.viewBooks("SELECT * FROM books",0);
System.out.println("Search Book:");
dao.viewBooks("SELECT * FROM books WHERE bookId=?",101);
dao.registerMember(new StudentMember(1,"Komala"));
dao.registerMember(new FacultyMember(2,"Rahul"));
dao.issueBook(101,-1);
dao.issueBook(101,1);
System.out.println("Available Books:");
dao.viewBooks("SELECT * FROM books WHERE availableCopies>0",0);
}
}
