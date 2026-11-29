import java.sql.*;
import java.util.*;

class Customer {
    String name, phone, city;

    Customer(String name, String phone, String city) {
        this.name = name;
        this.phone = phone;
        this.city = city;
    }

    public String toString() {
        return name + " " + phone + " " + city;
    }
}

public class App14 {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/shop", "root", "root");

        TreeMap<Integer, Customer> map = new TreeMap<>();

       
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM customers");

        while (rs.next()) {
            map.put(rs.getInt("customer_id"),
                new Customer(rs.getString("customer_name"),
                rs.getString("phone_number"),
                rs.getString("city")));
        }

       
        System.out.println("All Customers:");
        for (Map.Entry<Integer, Customer> e : map.entrySet())
            System.out.println(e.getKey() + " " + e.getValue());

      
        int id = 2;
        System.out.println("Search: " + map.get(id));

       
        System.out.println("First ID: " + map.firstKey());
        System.out.println("Last ID: " + map.lastKey());

      
        int updateId = 2;
        String phone = "9876543210";

        PreparedStatement ps = con.prepareStatement(
            "UPDATE customers SET phone_number=? WHERE customer_id=?");
        ps.setString(1, phone);
        ps.setInt(2, updateId);
        ps.executeUpdate();

        if (map.containsKey(updateId)) {
            Customer c = map.get(updateId);
            c.phone = phone;
        }

        System.out.println("After Update: " + map.get(updateId));

      
        System.out.println("Total Customers: " + map.size());

        con.close();
    }
}