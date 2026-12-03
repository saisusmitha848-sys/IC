class Sorting {
    public static void main(String[] args) {

        int a[] = {12, 35, 1, 10, 34, 35};

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int i=0; i<a.length; i++) {

            if(a[i] > largest) {
                second = largest;
                largest = a[i];
            }
            else if(a[i] > second && a[i] != largest) {
                second = a[i];
            }
        }

        if(second == Integer.MIN_VALUE)
            System.out.println("Second largest does not exist");
        else
            System.out.println("Second Largest = " + second);
    }
}