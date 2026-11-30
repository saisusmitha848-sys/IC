class EvenOdd {
    public static void main(String []args) {
        int n = 6;
        
        String result = (n % 2 == 0) ? "even" : "odd";
        System.out.println(n + "is" + result);

    }
}