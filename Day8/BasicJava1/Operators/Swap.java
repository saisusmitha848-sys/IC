class Swap {
    public static void main(String[] args) {
        int a = 1;
        int b = 2;
        int temp;

        temp = a;
        a = b;
        b = temp;
        System.out.println("After swapping:");
        System.out.println("a:" + a);
        System.out.println("b:" + b);
    }
}
