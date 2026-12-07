class Pattern3 {
    public static void main(App[] args) {

        for(int i=1; i<=5; i++) {
            for(int j=1; j<=i; j++) {
                System.out.print((char)(64+j));
            }
            System.out.println();
        }
    }
}
