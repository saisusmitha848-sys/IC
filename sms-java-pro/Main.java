import DBCONNECT.Dbconnect;

public class Main{
    public static void main(String[] args) {
        try{
           // Dbconnect dbc = new Dbconnect();
           Dbconnect.DBC();  
        } catch (Exception e) {
            System.out.println("Errorr !!");
        }
       
    }
}
