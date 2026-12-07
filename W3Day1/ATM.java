import java.util.Scanner;
class ATM {
    public static void main(App[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();

        System.out.print("Enter Withdrawal Amount: ");
        double amount = sc.nextDouble();

        if(amount <= 0)
            System.out.println("Invalid Amount");
        else if(balance - amount < 1000)
            System.out.println("Minimum Balance Required");
        else if(amount > balance)
            System.out.println("Insufficient Balance");
        else {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);
        }
    }
}
