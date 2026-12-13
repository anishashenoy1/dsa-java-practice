package BinarySearch;
//Given a positive integer n, find the square root of n. If n is not a perfect square, then return the floor value.
//Floor value of any number is the greatest Integer which is less than or equal to that number.
public class sqrt {
    public static int mySqrt(int n) {
        if(n==0) return 0;
        int lo = 1, hi = n;
        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(mid == n/mid) return mid;
            else if(mid > n/mid) hi = mid - 1;
            else lo = mid + 1;
        }
        return hi;
    }

    static void main() {
        int n = mySqrt(11);
        System.out.println(n);
    }
}
