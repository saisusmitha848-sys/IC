import java.util.Scanner;
class Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int last = n % 10;

        while(n >= 10) {
            n = n / 10;
        }

        System.out.println("First Digit = " + n);
        System.out.println("Last Digit = " + last);
    }
}
