package Arrays;

public class SecondMax {
    static void main() {
        int [] arr = {10,8,10,3,10,7,8};
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        //method 1 using single for loop
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max) {
                smax = max;
                max = arr[i];
            }
            else if(arr[i]>smax && arr[i]!=max) {
                smax = arr[i];
            }
        }
        // method 2 using 2 for loops
       // calculate max
//        for (int i = 0; i < arr.length; i++) {
//            if(arr[i]>max) max = arr[i];
//        }
//           // calculate second max
//        for (int i = 0; i < arr.length; i++) {
//            if(arr[i]>smax && arr[i]!=max) smax = arr[i];
//        }
        //TIME COMPLEXITY FOR BOTH METHODS IS SAME!!
        System.out.println(max);
        System.out.println(smax);
    }
}
