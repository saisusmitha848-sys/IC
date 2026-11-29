import java.sql.*;
import java.util.*;

class Product {
    int id, stock;
    String name;
    double price;

    Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String toString() {
        return id + " " + name + " " + price + " " + stock;
    }
}

public class App16 {
    public static void main(String[] args) throws Exception {
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/shop", "root", "root");

        ArrayList<Product> list = new ArrayList<>();
        HashMap<Integer, Double> map = new HashMap<>();

        
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");

        while (rs.next()) {
            Product p = new Product(
                rs.getInt("product_id"),
                rs.getString("product_name"),
                rs.getDouble("price"),
                rs.getInt("stock_quantity"));

            list.add(p);
            map.put(p.id, p.price);
        }

       
        System.out.println("All Products:");
        for (Product p : list)
            System.out.println(p);

       
        int searchId = 2;
        System.out.println("Price: " + map.get(searchId));

       
        System.out.println("Products above 5000:");
        for (Product p : list)
            if (p.price > 5000)
                System.out.println(p);

       
        int updateId = 2;
        double newPrice = 25000;

        PreparedStatement ps = con.prepareStatement(
            "UPDATE products SET price=? WHERE product_id=?");
        ps.setDouble(1, newPrice);
        ps.setInt(2, updateId);
        ps.executeUpdate();

       
        for (Product p : list)
            if (p.id == updateId)
                p.price = newPrice;

        map.put(updateId, newPrice);

       
        System.out.println("Final Product List:");
        for (Product p : list)
            System.out.println(p);

        con.close();
    }
}
