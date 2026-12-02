import java.util.Scanner;

class Price {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter old price: ");
        double oldPrice = sc.nextDouble();

        System.out.print("Enter new price: ");
        double newPrice = sc.nextDouble();

        double increase = ((newPrice - oldPrice) / oldPrice) * 100;

        System.out.println("Percentage increase: " + increase + "%");
    }
}
