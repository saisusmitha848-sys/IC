import java.sql.*;
import java.util.*;

class Order {
    int id;
    String customer, product, status;
    double amount;

    Order(int id, String customer, String product,
          double amount, String status) {
        this.id = id;
        this.customer = customer;
        this.product = product;
        this.amount = amount;
        this.status = status;
    }

    public String toString() {
        return id + " " + customer + " " + product +
               " " + amount + " " + status;
    }
}

public class App19 {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/shop", "root", "admin@123");

        LinkedHashMap<Integer, Order> orders = new LinkedHashMap<>();
        LinkedList<Order> pending = new LinkedList<>();

       
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM orders");

        while (rs.next()) {
            Order o = new Order(
                rs.getInt("order_id"),
                rs.getString("customer_name"),
                rs.getString("product_name"),
                rs.getDouble("total_amount"),
                rs.getString("order_status"));

            orders.put(o.id, o);

            if (o.status.equalsIgnoreCase("Pending"))
                pending.add(o);
        }

      
        System.out.println("All Orders:");
        for (Order o : orders.values())
            System.out.println(o);

       
        System.out.println("Pending Orders:");
        for (Order o : pending)
            System.out.println(o);

      
        if (!pending.isEmpty()) {
            Order o = pending.removeFirst();
            o.status = "Processed";

            PreparedStatement ps = con.prepareStatement(
                "UPDATE orders SET order_status=? WHERE order_id=?");

            ps.setString(1, o.status);
            ps.setInt(2, o.id);
            ps.executeUpdate();

            System.out.println("Processed Order: " + o);
        }

       
        System.out.println("Remaining Pending Orders:");
        for (Order o : pending)
            System.out.println(o);

        con.close();
    }
}