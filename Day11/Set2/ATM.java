import java.util.Scanner;
class ATM  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pin = 1234;
        int attempts = 3;
        int entered;
        boolean success = false;

        while(attempts > 0) {
            System.out.print("Enter 4-digit PIN: ");
            entered = sc.nextInt();

            if(entered == pin) {
                System.out.println("Access Granted");
                success = true;
                break;
            }
            else {
                attempts--;
                System.out.println("Incorrect PIN");
                System.out.println("Remaining Attempts: " + attempts);
            }
        }

        if(!success) {
            System.out.println("Account Temporarily Locked");
        }
    }
}
