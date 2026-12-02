import java.util.Scanner;

class GB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter MB: ");
        double mb = sc.nextDouble();

        System.out.print("Enter KB: ");
        double kb = sc.nextDouble();

        double gb = mb / 1024 + kb / (1024 * 1024);

        System.out.println("Total data in GB: " + gb);
    }
}
