class Search {
    public static void main(String[] args) {
        int a[] = {10, 20, 30, 40, 50};
        int search = 30;
        int found = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] == search) {
                found = 1;
                break;
            }
        }

        if (found == 1) {
            System.out.println("Element Found");
        } else {
            System.out.println("Element Not Found");
        }
    }
}