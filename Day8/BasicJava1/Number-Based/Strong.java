 class Strong {
    public static void main(String[] args) {
        int n = 145, temp = n, sum = 0;

        while (n > 0) {
            int digit = n % 10;
            int fact = 1;

            for (int i = 1; i <= digit; i++) {
                fact = fact * i;
            }

            sum = sum + fact;
            n = n / 10;
        }

        if (temp == sum)
            System.out.println("Strong Number");
        else
            System.out.println("Not Strong Number");
    }
}
