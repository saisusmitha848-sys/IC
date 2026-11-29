import java.sql.*;

class DBConnection {
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/registration_form",
            "root", "admin@123");
    }
}

class Product {
    private int productId, stockQuantity;
    private String productName, category;
    private double price;

    Product(int id, String name, String cat, double price, int stock) {
        this.productId=id;
        this.productName=name;
        this.category=cat;
        this.price=price;
        this.stockQuantity=stock;
    }

    public int getProductId() { return productId; }
    public String getProductName() { return productName; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }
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
            Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement("INSERT INTO products VALUES(?,?,?,?,?)");
            ps.setInt(1,p.getProductId());
            ps.setString(2,p.getProductName());
            ps.setString(3,p.getCategory());
            ps.setDouble(4,p.getPrice());
            ps.setInt(5,p.getStockQuantity());
            ps.executeUpdate();
            System.out.println("Product Added");
            con.close();
        } catch(Exception e) { System.out.println(e); }
    }

    public void viewProducts() {
        try {
            Connection con=DBConnection.getConnection();
            ResultSet rs=con.createStatement().executeQuery("SELECT * FROM products");
            while(rs.next()) display(rs);
            con.close();
        } catch(Exception e) { System.out.println(e); }
    }

    public void searchProduct(int id) {
        try {
            Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement("SELECT * FROM products WHERE productId=?");
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            if(rs.next()) display(rs);
            else System.out.println("Product Not Found");
            con.close();
        } catch(Exception e) { System.out.println(e); }
    }

    public void updateProduct(Product p) {
        try {
            Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement("UPDATE products SET productName=?,category=?,price=?,stockQuantity=? WHERE productId=?");
            ps.setString(1,p.getProductName());
            ps.setString(2,p.getCategory());
            ps.setDouble(3,p.getPrice());
            ps.setInt(4,p.getStockQuantity());
            ps.setInt(5,p.getProductId());
            int n=ps.executeUpdate();
            System.out.println(n>0?"Product Updated":"Product Not Found");
            con.close();
        } catch(Exception e) { System.out.println(e); }
    }

    public void deleteProduct(int id) {
        try {
            Connection con=DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement("DELETE FROM products WHERE productId=?");
            ps.setInt(1,id);
            int n=ps.executeUpdate();
            System.out.println(n>0?"Product Deleted":"Product Not Found");
            con.close();
        } catch(Exception e) { System.out.println(e); }
    }

    public void lowStock() {
        try {
            Connection con=DBConnection.getConnection();
            ResultSet rs=con.createStatement().executeQuery("SELECT * FROM products WHERE stockQuantity<10");
            while(rs.next()) display(rs);
            con.close();
        } catch(Exception e) { System.out.println(e); }
    }

    public void display(ResultSet rs) throws Exception {
        System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getDouble(4)+" "+rs.getInt(5));
    }
}

public class App4{
    public static void main(String[] args) {
        ProductDAO dao=new ProductDAO();

        dao.addProduct(new Product(101,"Laptop","Electronics",50000,20));
        dao.addProduct(new Product(102,"Mouse","Electronics",500,5));
        dao.addProduct(new Product(103,"Keyboard","Electronics",1000,8));

        System.out.println("All Products:");
        dao.viewProducts();

        System.out.println("Search Product:");
        dao.searchProduct(101);

        System.out.println("Update Product:");
        dao.updateProduct(new Product(101,"Dell Laptop","Electronics",55000,15));

        System.out.println("Delete Product:");
        dao.deleteProduct(103);

        System.out.println("Low Stock Products:");
        dao.lowStock();
    }
}