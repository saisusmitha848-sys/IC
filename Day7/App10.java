import java.sql.*;

abstract class Vehicle{
    private int id;
    private String name;
    private double rent;
    Vehicle(int id,String name,double rent){
        this.id=id;this.name=name;this.rent=rent;
    }
    public int getId(){return id;}
    public String getName(){return name;}
    public double getRent(){return rent;}
    abstract double calculateRent(int days);
}
class Car extends Vehicle{
    Car(int id,String name,double rent){super(id,name,rent);}
    double calculateRent(int days){return getRent()*days;}
}
class Bike extends Vehicle{
    Bike(int id,String name,double rent){super(id,name,rent);}
    double calculateRent(int days){return getRent()*days*0.9;}
}
class Truck extends Vehicle{
    Truck(int id,String name,double rent){super(id,name,rent);}
    double calculateRent(int days){return getRent()*days*1.2;}
}
class VehicleDAO{
    Connection con;
    VehicleDAO(Connection con){this.con=con;}
    void insert(Vehicle v,String type)throws Exception{
        PreparedStatement ps=con.prepareStatement("INSERT INTO vehicles VALUES(?,?,?,?,?)");
        ps.setInt(1,v.getId());ps.setString(2,v.getName());
        ps.setString(3,type);ps.setDouble(4,v.getRent());
        ps.setString(5,"Available");ps.executeUpdate();
        System.out.println("Vehicle inserted");
    }
    void display()throws Exception{
        ResultSet rs=con.createStatement().executeQuery("SELECT * FROM vehicles WHERE availability='Available'");
        while(rs.next())System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getDouble(4));
    }
    void search(int id)throws Exception{
        PreparedStatement ps=con.prepareStatement("SELECT * FROM vehicles WHERE vehicleId=?");
        ps.setInt(1,id);ResultSet rs=ps.executeQuery();
        if(rs.next())System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(5));
        else System.out.println("Vehicle not found");
    }
    void rentVehicle(int id)throws Exception{
        PreparedStatement ps=con.prepareStatement("UPDATE vehicles SET availability='Rented' WHERE vehicleId=? AND availability='Available'");
        ps.setInt(1,id);
        System.out.println(ps.executeUpdate()>0?"Vehicle rented":"Vehicle not available");
    }
}
public class App10 {
    public static void main(String[] args){
        try{
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/registration_form","root","Komala@2126");
            VehicleDAO dao=new VehicleDAO(con);
            Vehicle v1=new Car(1,"Swift",2000);
            Vehicle v2=new Bike(2,"Honda",500);
            Vehicle v3=new Truck(3,"Tata",4000);
            dao.insert(v1,"Car");dao.insert(v2,"Bike");dao.insert(v3,"Truck");
            System.out.println("Available Vehicles:");
            dao.display();
            System.out.println("Search Vehicle:");
            dao.search(1);
            dao.rentVehicle(1);
            System.out.println("Rental Charges:");
            Vehicle[] vehicles={v1,v2,v3};
            for(Vehicle v:vehicles)System.out.println(v.getName()+" "+v.calculateRent(3));
            con.close();
        }catch(Exception e){System.out.println(e);}
    }
}
