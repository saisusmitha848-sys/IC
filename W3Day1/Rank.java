import java.util.Scanner;
class Rank {
    public static void main(App[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int marks[] = new int[n];
        int rank[] = new int[n];

        for(int i=0; i<n; i++) {
            System.out.print("Enter marks: ");
            marks[i] = sc.nextInt();
        }

        for(int i=0; i<n; i++) {
            rank[i] = 1;

            for(int j=0; j<n; j++) {
                if(marks[j] > marks[i])
                    rank[i]++;
            }
        }

        System.out.println("Top Three Students:");

        for(int r=1; r<=3 && r<=n; r++) {
            for(int i=0; i<n; i++) {
                if(rank[i] == r)
                    System.out.println("Rank " + r + ": " + marks[i]);
            }
        }
    }
}
