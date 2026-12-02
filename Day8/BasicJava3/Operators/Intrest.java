import java.util.Scanner;

class Intrest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double p = sc.nextDouble();

        System.out.print("Enter annual interest rate: ");
        double r = sc.nextDouble();

        System.out.print("Enter number of years: ");
        int t = sc.nextInt();

        double si = (p * r * t) / 100;

        double balance = p + si;

        System.out.println("Simple interest: " + si);
        System.out.println("Final balance: " + balance);
    }
}
