import java.util.Scanner;
class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int a[] = new int[n-1];
        int sum = 0;

        System.out.println("Enter array elements:");
        for(int i=0; i<n-1; i++) {
            a[i] = sc.nextInt();
            sum = sum + a[i];
        }

        int total = n * (n+1) / 2;
        int missing = total - sum;

        System.out.println("Missing Number = " + missing);
    }
}
