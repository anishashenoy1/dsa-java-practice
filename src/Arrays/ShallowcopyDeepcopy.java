package Arrays;

import java.util.Arrays;

public class ShallowcopyDeepcopy {
    static void main() {
        int[] arr = {1,2,3,4};
        int[] x = arr; // x is shallow copy of arr...ie changes in x will reflect in arr cuz they r 2 reference variables pointing to same array
        x[0] = 100;
        System.out.println(arr[0]);  //100 cuz changes get reflected
        int[] y = Arrays.copyOf(arr,arr.length); //deep copy
        y[1] = 34;
        for (int i = 0; i < y.length; i++) {
            System.out.print(y[i]+" ");

        }
        System.out.println();
        System.out.println(arr[1]); //arr doesn't change cuz y is deep copy of arr

        //ANOTHER METHOD FOR DEEP COPY
        int[] a = {3,7,65,88,9};
        int[] b = new int[a.length];
        for (int i = 0; i < b.length; i++) {
            b[i]=a[i]; //deep copy...ie creates new array
            System.out.print(b[i]+" ");

        }
    }
}
