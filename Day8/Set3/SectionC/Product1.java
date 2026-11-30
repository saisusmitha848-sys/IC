class Product1 {
    private int productId;
    private String productName;
    private double price;
    Product1(int id, String name, double p) {
        productId = id;
        productName = name;
        price = p;
    }
    int getProductId() {
        return productId;
    }
    String getProductName() {
        return productName;
    }
    double getPrice() {
        return price;
    }
    void setPrice(double p) {
        price = p;
    }
   void displayDetails() {
        System.out.println("ID: " + productId);
        System.out.println("Name: " + productName);
        System.out.println("Price: " + price);
    }
    public static void main(String[] args) {
        Product1 p = new Product1(101, "Laptop", 50000);
        p.displayDetails();
    }
}