import java.util.Arrays;
class Zero {
    public static void main(String[] args) {

        int a[] = {0, 5, 0, 3, 12, 0, 8};

        int index = 0;

        for(int i=0; i<a.length; i++) {
            if(a[i] != 0) {
                a[index] = a[i];
                index++;
            }
        }

        while(index < a.length) {
            a[index] = 0;
            index++;
        }

        System.out.println(Arrays.toString(a));
    }
}
