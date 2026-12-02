class Temp {
    public static void main(String[] args) {
        int a = 3;
        int b = 25;

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After swapping:");
        System.out.println("a:" + a);
        System.out.println("b:" + b);
    }
}
