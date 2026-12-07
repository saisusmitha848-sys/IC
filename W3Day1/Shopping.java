import java.util.Scanner;
public class Shopping {
    public static void main(App [] args){

        Scanner sc = new Scanner(System.in);

        double subtotal = 0;
        double price,amount;
        int quantity;

        for(int i=1; i<=5; i++) {

            System.out.println("Enter the price of a product:" + i);
            price = sc.nextDouble();

            System.out.println("Enter a quantity of a product:" +i);
            quantity = sc.nextInt();

            amount = price*quantity;
            subtotal = subtotal + amount;

            double gst = subtotal * 18/100;
            double discount = 0;

            if(subtotal > 3000){
                discount = subtotal * 5/100;
            }

            double finalBill = subtotal + gst - discount;

            System.out.println("Subtotal:" + subtotal);
            System.out.println("GST:" + gst);
            System.out.println("Discount:" + discount);
            System.out.println("FinalBill:" + finalBill);
        }
        
    }
}
