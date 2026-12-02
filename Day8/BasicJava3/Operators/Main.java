import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter login hour: ");
        int h1 = sc.nextInt();

        System.out.print("Enter login minutes: ");
        int m1 = sc.nextInt();

        System.out.print("Enter logout hour: ");
        int h2 = sc.nextInt();

        System.out.print("Enter logout minutes: ");
        int m2 = sc.nextInt();

        int start = h1 * 60 + m1;
        int end = h2 * 60 + m2;

        if (end < start)
            end = end + 24 * 60;

        int total = end - start;

        System.out.println("Working hours: " + total / 60);
        System.out.println("Working minutes: " + total % 60);
    }
}