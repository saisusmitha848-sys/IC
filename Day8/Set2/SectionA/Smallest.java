class Smallest {
    public static void main(String[] args) {
        int a = 3, b = 5, c = 9;

        if (a < b && a < c)
            System.out.println(a + " is smallest");
        else if (b < c)
            System.out.println(b + " is smallest");
        else
            System.out.println(c + " is smallest");
    }
}