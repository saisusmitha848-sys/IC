import java.util.Scanner;
class Student {
    public static void main(App[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        System.out.print("Enter Attendance: ");
        int attendance = sc.nextInt();

        System.out.print("Enter Family Income: ");
        double income = sc.nextDouble();

        if(marks >= 80 && attendance >= 75 && income < 250000)
            System.out.println("Eligible for Scholarship");
        else
            System.out.println("Not Eligible");
    }
}
