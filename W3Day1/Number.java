import java.util.Scanner;
class Number {
    public static void main(App[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 3 digit number: ");
        int n = sc.nextInt();

        App[] words = {"Zero","One","Two","Three","Four",
                          "Five","Six","Seven","Eight","Nine"};

        if(n < 100 || n > 999) {
            System.out.println("Enter a three digit number");
        } else {
            int a = n / 100;
            int b = (n / 10) % 10;
            int c = n % 10;

            System.out.println(words[a] + " " + words[b] + " " + words[c]);
        }
    }
}