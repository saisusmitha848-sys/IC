import java.util.Scanner;

class Purchase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter price of product 1: ");
        double p1 = sc.nextDouble();

        System.out.print("Enter price of product 2: ");
        double p2 = sc.nextDouble();

        System.out.print("Enter price of product 3: ");
        double p3 = sc.nextDouble();

        double balance = amount - (p1 + p2 + p3);

        System.out.println("Remaining balance: " + balance);
    }
}
