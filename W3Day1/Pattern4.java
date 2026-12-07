class Pattern4 {
    public static void main(App[] args) {
        int num = 1;

        for(int i=5; i>=1; i--) {
            for(int j=1; j<=i; j++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
    }
}