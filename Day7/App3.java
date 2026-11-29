import java.sql.*;

class DBConnection {
    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/registration_form";
        String username = "root";
        String pass = "your_password";

        return DriverManager.getConnection(url, username, pass);
    }
}

class Product {
    private int productId;
    private String productName;
    private String category;
    private double price;
    private int stockQuantity;

    Product(int productId, String productName, String category, double price, int stockQuantity) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }
}

interface ProductOperations {
    void addProduct(Product p);
    void viewProducts();
    void searchProduct(int id);
    void updateProduct(Product p);
    void deleteProduct(int id);
}

class ProductDAO implements ProductOperations {

    public void addProduct(Product p) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO products VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setString(3, p.getCategory());
            ps.setDouble(4, p.getPrice());
            ps.setInt(5, p.getStockQuantity());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Product added successfully");
            }

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public void viewProducts() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM products";
            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("Product ID: " + rs.getInt("productId"));
                System.out.println("Product Name: " + rs.getString("productName"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Stock: " + rs.getInt("stockQuantity"));
                System.out.println("-------------------------");
            }

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public void searchProduct(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM products WHERE productId=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Product ID: " + rs.getInt("productId"));
                System.out.println("Product Name: " + rs.getString("productName"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Stock: " + rs.getInt("stockQuantity"));
            }
            else {
                System.out.println("Product not found");
            }

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public void updateProduct(Product p) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE products SET productName=?, category=?, price=?, stockQuantity=? WHERE productId=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, p.getProductName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getStockQuantity());
            ps.setInt(5, p.getProductId());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Product updated successfully");
            }
            else {
                System.out.println("Product not found");
            }

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deleteProduct(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM products WHERE productId=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Product deleted successfully");
            }
            else {
                System.out.println("Product not found");
            }

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public void lowStockProducts() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM products WHERE stockQuantity < 10";
            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("Low Stock Products:");

            while (rs.next()) {
                System.out.println("Product ID: " + rs.getInt("productId"));
                System.out.println("Product Name: " + rs.getString("productName"));
                System.out.println("Stock: " + rs.getInt("stockQuantity"));
                System.out.println("-------------------------");
            }

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}

public class App3 {
    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        Product p1 = new Product(101, "Laptop", "Electronics", 50000, 20);
        Product p2 = new Product(102, "Mouse", "Electronics", 500, 5);
        Product p3 = new Product(103, "Keyboard", "Electronics", 1000, 8);

      
        dao.addProduct(p1);
        dao.addProduct(p2);
        dao.addProduct(p3);

        
        System.out.println("\nAll Products:");
        dao.viewProducts();

    
        System.out.println("\nSearch Product:");
        dao.searchProduct(101);

        
        System.out.println("\nUpdate Product:");
        Product p4 = new Product(101, "Dell Laptop", "Electronics", 55000, 15);
        dao.updateProduct(p4);

      
        System.out.println("\nDelete Product:");
        dao.deleteProduct(103);

      
        System.out.println("\nLow Stock Products:");
        dao.lowStockProducts();
    }
}
