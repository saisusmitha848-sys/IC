class Divisible {
    public static void main(String[] args) {
        int n = 30;
        
        if (n % 5 == 0 && n % 11 == 0) {
            System.out.println("Divisible by both 5 and 11");
        } else {
            System.out.println("Not Divisible by both");
        }
    }
}
