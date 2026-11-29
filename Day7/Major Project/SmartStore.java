import java.sql.*;
import java.util.*;

public class SmartStore {
    static Scanner sc = new Scanner(System.in);
    static Connection con;
    static ArrayList<Product> products = new ArrayList<>();
    static HashMap<Integer, Product> map = new HashMap<>();
    static HashSet<String> categories = new HashSet<>();
    static TreeSet<Double> prices = new TreeSet<>();
    static LinkedList<CartItem> cart = new LinkedList<>();
    static LinkedHashSet<Integer> recent = new LinkedHashSet<>();

    static class Product {
        int id, stock;
        String name, category;
        double price;
        Product(int i, String n, String c, double p, int s) {
            id=i; name=n; category=c; price=p; stock=s;
        }
    }

    static class Customer {
        int id;
        String name, phone;
        Customer(int i, String n, String p) {
            id=i; name=n; phone=p;
        }
    }

    static class CartItem {
        Product p;
        int qty;
        CartItem(Product p, int q) { this.p=p; qty=q; }
        double total() { return p.price*qty; }
    }

    static abstract class Payment {
        abstract void pay(double amount);
    }

    static class Cash extends Payment {
        void pay(double a) { System.out.println("Cash paid: "+a); }
    }

    static class UPI extends Payment {
        void pay(double a) { System.out.println("UPI paid: "+a); }
    }

    static class Card extends Payment {
        void pay(double a) { System.out.println("Card paid: "+a); }
    }

    static void load() throws Exception {
        products.clear(); map.clear();
        categories.clear(); prices.clear();
        Statement st=con.createStatement();
        ResultSet r=st.executeQuery("SELECT * FROM products");
        while(r.next()) {
            Product p=new Product(r.getInt(1),r.getString(2),
                r.getString(3),r.getDouble(4),r.getInt(5));
            products.add(p); map.put(p.id,p);
            categories.add(p.category); prices.add(p.price);
        }
    }

    static void addProduct() throws Exception {
        System.out.print("ID Name Category Price Stock Supplier: ");
        int id=sc.nextInt(); String n=sc.next();
        String c=sc.next(); double p=sc.nextDouble();
        int s=sc.nextInt(); String sup=sc.next();
        PreparedStatement ps=con.prepareStatement(
            "INSERT INTO products VALUES(?,?,?,?,?,?)");
        ps.setInt(1,id); ps.setString(2,n);
        ps.setString(3,c); ps.setDouble(4,p);
        ps.setInt(5,s); ps.setString(6,sup);
        ps.executeUpdate(); load();
    }

    static void viewProducts() throws Exception {
        load();
        for(Product p:products)
            System.out.println(p.id+" "+p.name+" "+p.category+
                " Rs."+p.price+" Stock:"+p.stock);
        System.out.println("Categories: "+categories);
        System.out.println("Sorted prices: "+prices);
    }

    static void searchProduct() {
        System.out.print("Product ID: ");
        int id=sc.nextInt();
        Product p=map.get(id);
        if(p==null) System.out.println("Not found");
        else {
            System.out.println(p.name+" Rs."+p.price+" Stock:"+p.stock);
            recent.add(id);
        }
    }

    static void updateProduct() throws Exception {
        System.out.print("ID New Price New Stock: ");
        int id=sc.nextInt(); double price=sc.nextDouble();
        int stock=sc.nextInt();
        PreparedStatement ps=con.prepareStatement(
            "UPDATE products SET price=?,stock=? WHERE id=?");
        ps.setDouble(1,price); ps.setInt(2,stock); ps.setInt(3,id);
        ps.executeUpdate(); load();
    }

    static void deleteProduct() throws Exception {
        System.out.print("Product ID: ");
        int id=sc.nextInt();
        PreparedStatement ps=con.prepareStatement(
            "DELETE FROM products WHERE id=? AND id NOT IN " +
            "(SELECT product_id FROM sale_items)");
        ps.setInt(1,id);
        System.out.println(ps.executeUpdate()>0?
            "Deleted":"Cannot delete product");
        load();
    }

    static void addCustomer() throws Exception {
        System.out.print("ID Name Phone Email City: ");
        int id=sc.nextInt(); String n=sc.next();
        String ph=sc.next(), email=sc.next(), city=sc.next();
        PreparedStatement ps=con.prepareStatement(
            "INSERT INTO customers VALUES(?,?,?,?,?)");
        ps.setInt(1,id); ps.setString(2,n);
        ps.setString(3,ph); ps.setString(4,email);
        ps.setString(5,city); ps.executeUpdate();
    }

    static void addCart() throws Exception {
        load();
        System.out.print("Product ID Quantity: ");
        int id=sc.nextInt(), q=sc.nextInt();
        Product p=map.get(id);
        if(p==null || q<=0 || q>p.stock) {
            System.out.println("Invalid product or stock");
            return;
        }
        for(CartItem i:cart)
            if(i.p.id==id) { i.qty+=q; return; }
        cart.add(new CartItem(p,q));
    }

    static double total() {
        double sum=0;
        for(CartItem i:cart) sum+=i.total();
        return sum;
    }

    static void checkout() throws Exception {
        if(cart.isEmpty()) return;
        System.out.print("Customer ID: ");
        int cid=sc.nextInt();
        System.out.print("Payment 1.Cash 2.UPI 3.Card: ");
        int choice=sc.nextInt();
        Payment payment=choice==1?new Cash():
                        choice==2?new UPI():new Card();
        double amount=total();
        con.setAutoCommit(false);
        try {
            PreparedStatement ps=con.prepareStatement(
                "INSERT INTO sales(customer_id,total,payment) VALUES(?,?,?)",
                Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1,cid); ps.setDouble(2,amount);
            ps.setString(3,choice==1?"Cash":choice==2?"UPI":"Card");
            ps.executeUpdate();
            ResultSet r=ps.getGeneratedKeys(); r.next();
            int sale=r.getInt(1);

            for(CartItem i:cart) {
                ps=con.prepareStatement(
                    "INSERT INTO sale_items(sale_id,product_id,quantity,price,subtotal) VALUES(?,?,?,?,?)");
                ps.setInt(1,sale); ps.setInt(2,i.p.id);
                ps.setInt(3,i.qty); ps.setDouble(4,i.p.price);
                ps.setDouble(5,i.total()); ps.executeUpdate();

                ps=con.prepareStatement(
                    "UPDATE products SET stock=stock-? WHERE id=? AND stock>=?");
                ps.setInt(1,i.qty); ps.setInt(2,i.p.id);
                ps.setInt(3,i.qty);
                if(ps.executeUpdate()!=1) throw new Exception("Insufficient stock");

                ps=con.prepareStatement(
                    "INSERT INTO stock_history(product_id,change_type,quantity) VALUES(?,'SALE',?)");
                ps.setInt(1,i.p.id); ps.setInt(2,i.qty);
                ps.executeUpdate();
            }
            con.commit(); payment.pay(amount);
            System.out.println("Bill: Rs."+amount+" Sale ID:"+sale);
            cart.clear(); load();
        } catch(Exception e) {
            con.rollback(); System.out.println(e.getMessage());
        } finally { con.setAutoCommit(true); }
    }

    static void reports() throws Exception {
        Statement st=con.createStatement();
        ResultSet r=st.executeQuery(
            "SELECT SUM(total),AVG(total),COUNT(*) FROM sales");
        if(r.next()) System.out.println("Revenue:"+r.getDouble(1)+
            " Average:"+r.getDouble(2)+" Sales:"+r.getInt(3));
        r=st.executeQuery(
            "SELECT name,stock FROM products WHERE stock<10");
        while(r.next()) System.out.println("Low stock: "+
            r.getString(1)+" "+r.getInt(2));
    }

    public static void main(String[] args) throws Exception {
        con=DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/retail_store",
            "root","password");
        load();
        while(true) {
            System.out.println("\n1.Add Product 2.View 3.Search 4.Update"+
                " 5.Delete 6.Customer 7.Cart 8.Bill 9.Reports 10.Exit");
            int ch=sc.nextInt();
            try {
                switch(ch) {
                    case 1: addProduct(); break;
                    case 2: viewProducts(); break;
                    case 3: searchProduct(); break;
                    case 4: updateProduct(); break;
                    case 5: deleteProduct(); break;
                    case 6: addCustomer(); break;
                    case 7: addCart(); break;
                    case 8: checkout(); break;
                    case 9: reports(); break;
                    case 10: con.close(); return;
                    default: System.out.println("Invalid choice");
                }
            } catch(Exception e) {
                System.out.println("Error: "+e.getMessage());
            }
        }
    }
}