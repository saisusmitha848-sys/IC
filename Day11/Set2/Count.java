import java.util.Scanner;
class Count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a[] = {10, -5, 0, 20, -8, 0};

        int positive = 0, negative = 0, zero = 0;

        for(int i=0; i<a.length; i++) {
            if(a[i] > 0)
                positive++;
            else if(a[i] < 0)
                negative++;
            else
                zero++;
        }

        System.out.println("Positive = " + positive);
        System.out.println("Negative = " + negative);
        System.out.println("Zeros = " + zero);
    }
}
