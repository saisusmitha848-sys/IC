abstract class Product {
    int productId;
    String productName;
    double price;
    Product(int id, String name, double p) {
        productId = id;
        productName = name;
        price = p;
    }
    abstract double calculateDiscount();
}
class Electronics extends Product {
    Electronics(int id, String name, double p) {
        super(id, name, p);
    }
    double calculateDiscount() {
        return price * 10 / 100;
    }
    public static void main(String[] args) {
        Electronics e = new Electronics(101, "Laptop", 50000);

        double discount = e.calculateDiscount();

        System.out.println("Original Price: " + e.price);
        System.out.println("Discount: " + discount);
        System.out.println("Final Price: " + (e.price - discount));
    }
}