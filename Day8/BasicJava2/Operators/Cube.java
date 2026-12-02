import java.util.Scanner;

class Cube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side: ");
        double side = sc.nextDouble();

        double volume = side * side * side;

        System.out.println("Volume = " + volume);
    }
}
