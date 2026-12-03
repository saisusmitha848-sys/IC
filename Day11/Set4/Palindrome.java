import java.util.Scanner;
class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        int start = 0;
        int end = s.length() - 1;
        boolean flag = true;

        while(start < end) {
            if(s.charAt(start) != s.charAt(end)) {
                flag = false;
                break;
            }

            start++;
            end--;
        }

        if(flag)
            System.out.println("Palindrome");
        else
            System.out.println("Not a Palindrome");
    }
}