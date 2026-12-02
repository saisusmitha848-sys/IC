import java.util.Scanner;

class GST {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product price: ");
        double price = sc.nextDouble();

        System.out.print("Enter GST percentage: ");
        double gst = sc.nextDouble();

        double gstAmount = price * gst / 100;
        double total = price + gstAmount;

        System.out.println("GST amount = " + gstAmount);
        System.out.println("Final amount = " + total);
    }
}
