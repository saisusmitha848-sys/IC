import java.util.Scanner;
    public class Attandance {
    public static void main(App[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Monthly Salary: ");
        double salary = sc.nextDouble();

        System.out.print("Working Days: ");
        int days = sc.nextInt();

        System.out.print("Present Days: ");
        int present = sc.nextInt();

        double perDay = salary / days;
        double payable = perDay * present;

        System.out.println("Payable Salary: " + payable);
    }
}

