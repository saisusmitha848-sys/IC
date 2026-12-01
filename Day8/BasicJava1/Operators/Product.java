import java.util.Scanner;

class Product {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter unit price: ");
        double price = sc.nextDouble();

        double total = quantity * price;

        System.out.println("Total price = " + total);
    }
}
