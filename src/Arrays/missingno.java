package Arrays;
//You are given an array arr[] of size n - 1 that contains distinct integers in the range from 1 to n (inclusive). This array represents a permutation of the integers from 1 to n with one element missing.
public class missingno {
    public static int missingNum(int arr[]) {
        long n = arr.length + 1; //long bcz int can store only upto 2^31 values not more...n * n+1 can exceed so use long
        long expected = n * (n + 1) / 2;
        long actual = 0;
        for(int ele: arr)
            actual += ele;
        return (int)(expected -actual); //typecast long to int
    }
    static void main() {
        int[] arr = {1,2,3,5,6,4,8};
        int missing = missingNum(arr);
        System.out.println(missing);
    }
}
