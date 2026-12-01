import java.util.Scanner;

class Bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter bill amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discount = sc.nextDouble();

        double discountAmount = amount * discount / 100;
        double total = amount - discountAmount;

        System.out.println("Total bill = " + total);
    }
}