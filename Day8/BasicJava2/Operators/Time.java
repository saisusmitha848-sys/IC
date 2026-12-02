import java.util.Scanner;

class Time {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter minutes: ");
        int minutes = sc.nextInt();

        int hours = minutes / 60;
        int remaining = minutes % 60;

        System.out.println("Hours = " + hours);
        System.out.println("Remaining minutes = " + remaining);
    }
}
