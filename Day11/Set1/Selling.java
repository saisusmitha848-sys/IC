import java.util.Scanner;
class Selling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Cost Price: ");
        double cp = sc.nextDouble();

        System.out.print("Enter Profit Percentage: ");
        double p = sc.nextDouble();

        double sp = cp + (cp * p / 100);

        System.out.println("Selling Price = " + sp);
    }
}