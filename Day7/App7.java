7th one
import java.sql.*;
class DBConnection{
    static Connection getConnection() throws Exception{
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/registration_form","root","Komala@2126");
    }
}
class Customer{
    private int customerId;
    private String customerName;
    Customer(int id,String name){
        customerId=id;
        customerName=name;
    }
    public int getCustomerId(){return customerId;}
    public String getCustomerName(){return customerName;}
    public void setCustomerName(String name){customerName=name;}
}
class Product{
    private int productId;
    private String productName;
    private double price;
    Product(int id,String name,double price){
        productId=id;
        productName=name;
        this.price=price;
    }
    public int getProductId(){return productId;}
    public String getProductName(){return productName;}
    public double getPrice(){return price;}
    public void setPrice(double price){this.price=price;}
}
class Order{
    private int orderId;
    private Customer customer;
    private Product product;
    private int quantity;
    Order(int id,Customer customer,Product product,int quantity){
        orderId=id;
        this.customer=customer;
        this.product=product;
        this.quantity=quantity;
    }
    public int getOrderId(){return orderId;}
    public Customer getCustomer(){return customer;}
    public Product getProduct(){return product;}
    public int getQuantity(){return quantity;}
    public double getTotalAmount(){return product.getPrice()*quantity;}
}
public class App7 {
    public static void main(String[] args){
        try{
            Connection con=DBConnection.getConnection();
            Customer c=new Customer(1,"Komala");
            Product p=new Product(101,"Laptop",50000);
            Order o=new Order(1001,c,p,2);
            PreparedStatement ps=con.prepareStatement("INSERT INTO customers VALUES(?,?)");
            ps.setInt(1,c.getCustomerId());
            ps.setString(2,c.getCustomerName());
            ps.executeUpdate();
            ps=con.prepareStatement("INSERT INTO products VALUES(?,?,?)");
            ps.setInt(1,p.getProductId());
            ps.setString(2,p.getProductName());
            ps.setDouble(3,p.getPrice());
            ps.executeUpdate();
            ps=con.prepareStatement("INSERT INTO orders VALUES(?,?,?,?,?)");
            ps.setInt(1,o.getOrderId());
            ps.setInt(2,o.getCustomer().getCustomerId());
            ps.setInt(3,o.getProduct().getProductId());
            ps.setInt(4,o.getQuantity());
            ps.setDouble(5,o.getTotalAmount());
            ps.executeUpdate();
            System.out.println("Order inserted successfully");
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("SELECT c.customer_name,p.product_name,o.quantity,o.total_amount FROM orders o JOIN customers c ON o.customer_id=c.customer_id JOIN products p ON o.product_id=p.product_id");
            System.out.println("Customer Name\tProduct Name\tQuantity\tTotal Amount");
            while(rs.next()){
                System.out.println(rs.getString("customer_name")+"\t"+rs.getString("product_name")+"\t"+rs.getInt("quantity")+"\t"+rs.getDouble("total_amount"));
            }
            con.close();
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
