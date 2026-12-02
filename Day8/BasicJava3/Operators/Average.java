import java.util.Scanner;

class Average{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter classes attended: ");
        int attended = sc.nextInt();

        System.out.print("Enter total classes: ");
        int total = sc.nextInt();

        double percentage = (attended * 100.0) / total;

        System.out.println("Attendance percentage: " + percentage + "%");
    }
}
