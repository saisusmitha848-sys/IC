import java.util.Scanner;

class Minimum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount: ");
        int amount = sc.nextInt();

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        for (int i = 0; i < notes.length; i++) {
            int count = amount / notes[i];

            if (count > 0) {
                System.out.println(notes[i] + " notes: " + count);
            }

            amount = amount % notes[i];
        }
    }
}