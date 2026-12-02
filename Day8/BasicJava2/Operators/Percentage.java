import java.util.Scanner;

class Percentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter five subject marks: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();

        int total = a + b + c + d + e;
        double percentage = total / 5.0;

        System.out.println("Total marks = " + total);
        System.out.println("Percentage = " + percentage + "%");
    }
}
