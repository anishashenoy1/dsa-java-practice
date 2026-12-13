package Arrays;

public class maxofarray {
    static void main() {
        int[] arr = {-6,-8,-14,-2,56,23,0,89,47,-7};

//        int sum = 0;
//        for (int i = 0; i < arr.length; i++) {
//            sum += arr[i];
//        }
//        System.out.println(sum);
//        int max = arr[0];   OR
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > max) max = arr[i];
        }
        System.out.println(max);
    }
}


