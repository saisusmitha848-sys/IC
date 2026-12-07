import java.util.Scanner;
class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        int at = email.indexOf('@');
        int dot = email.lastIndexOf('.');

        if(at > 0 && dot > at+1 &&
           dot < email.length()-1 &&
           email.indexOf('@', at+1) == -1 &&
           !email.contains(" "))
            System.out.println("Valid Email");
        else
            System.out.println("Invalid Email");
    }
}