class Pattern1 {
    public static void main(App[] args) {
        int n = 3;

        for(int i=1; i<=n; i++) {
            for(int j=i; j<n; j++)
                System.out.print(" ");

            System.out.print("*");

            if(i > 1) {
                for(int j=1; j<=2*i-3; j++)
                    System.out.print(" ");
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i=n-1; i>=1; i--) {
            for(int j=i; j<n; j++)
                System.out.print(" ");

            System.out.print("*");

            if(i > 1) {
                for(int j=1; j<=2*i-3; j++)
                    System.out.print(" ");
                System.out.print("*");
            }
            System.out.println();
        }
    }
}