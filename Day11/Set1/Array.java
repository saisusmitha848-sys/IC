import java.util.Scanner;
import java.util.Arrays;

class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");
        for(int i=0; i<n; i++) {
            a[i] = sc.nextInt();
        }

        if(n > 1) {
            int temp = a[0];

            for(int i=0; i<n-1; i++) {
                a[i] = a[i+1];
            }

            a[n-1] = temp;
        }

        System.out.println("After Left Rotation: " + Arrays.toString(a));
    }
}