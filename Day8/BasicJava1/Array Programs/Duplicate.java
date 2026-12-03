public class Duplicate {
    public static void main(String[] args) {
        int a[] = {10, 20, 10, 30, 20, 40};

        System.out.println("Array without duplicates:");

        for (int i = 0; i < a.length; i++) {
            int count = 0;

            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    count++;
                    break;
                }
            }

            if (count == 0) {
                System.out.println(a[i]);
            }
        }
    }
}

