import java.util.Scanner;
class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a[] = {10, 20, 30, 40, 50};
        int sum = 0;

        for(int i=0; i<a.length; i+=2) {
            sum = sum + a[i];
        }

        System.out.println("Sum = " + sum);
    }
}