import java.util.Scanner;
class Repeated {
    public static void main(App[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int count = 0;
        int temp = n;

        while(temp > 0) {
            count++;
            temp = temp / 10;
        }

        int div = 1;
        for(int i=1; i<count; i++)
            div = div * 10;

        while(div > 0) {
            int digit = n / div;

            for(int j=1; j<=count; j++)
                System.out.print(digit);

            System.out.print(" ");
            n = n % div;
            div = div / 10;
            count--;
        }
    }
}
