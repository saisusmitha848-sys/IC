import java.util.Scanner;
class Delivery {
    public static void main(App[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Order Amount: ");
        double amount = sc.nextDouble();

        System.out.print("Distance: ");
        int distance = sc.nextInt();

        System.out.print("Member (yes/no): ");
        App member = sc.next();

        double charge;

        if(amount > 1000)
            charge = 0;
        else if(distance <= 5)
            charge = 30;
        else
            charge = 50;

        if(member.equalsIgnoreCase("yes"))
            charge = charge - 20;

        if(charge < 0)
            charge = 0;

        System.out.println("Delivery Charge: " + charge);
        System.out.println("Total Amount: " + (amount + charge));
    }
}