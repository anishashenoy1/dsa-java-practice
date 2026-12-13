package BinarySearch;
//You have n coins and you want to build a staircase with these coins.
// The staircase consists of k rows where the ith row has exactly i coins. The last row of the staircase may be incomplete.
//Given the integer n, return the number of complete rows of the staircase you will build.
//eg  n = 5 output should be 2... cuz last row (3rd row) is not complete
// *
// * *
// * *
//method 1 - using quadratic formula
public class arrangecoins {
    public int sqrt(long n) {
        if(n==0) return 0;
        long lo = 1, hi = n;
        while(lo<=hi){
            long mid = lo + (hi-lo)/2;
            if(mid == n/mid) return (int)mid;
            else if(mid > n/mid) hi = mid - 1;
            else lo = mid + 1;
        }
        return (int)hi;
    }
    public int arrangeCoins1(int n) {
        long m = (long)n;
        return (sqrt(8*m+1) - 1)/2;
    }
//method 2 - using binary search
public static int arrangeCoins(int n) {
    long lo = 0, hi = n, ans = 0;
    while(lo<=hi){
        long k = lo + (hi-lo)/2;
        long m = k*(k+1)/2;
        if(m==n) return (int)k;
        else if(m>n){

            hi = k - 1;
        }
        else {
            ans = k;
            lo = k + 1;
        }
    }
    return (int)(ans);
}

    static void main() {
        int x = arrangeCoins(5);
        System.out.println(x);
    }
}
