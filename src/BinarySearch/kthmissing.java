package BinarySearch;
//MISSING NO'S BETWEEN 1 TO N
public class kthmissing {
    public static int kthMissing(int[] arr, int k) {
        int lo = 0, hi = arr.length - 1;
        while(lo<=hi){
            int mid = (lo+hi)/2;
            int correctNo = mid + 1; // 1,2,3,.....n each ele = its index + 1
            int missingTerms = arr[mid] - correctNo;
            if(missingTerms>=k) hi = mid - 1; // if missing no of terms is more than k so obv we find kth smallest in left half
            else lo = mid + 1;
        }
        return hi + 1 + k; // or lo + k
    }

    static void main() {
        int [] arr1 = {1,2,3,4,5,7,8,9}; // 1st missing 6...thn 10,11,12...so on
        int k = kthMissing(arr1,2);
        int [] arr2 = {4,5,6,7}; //missing - 1,2,3,8,9.....
        int x = kthMissing(arr2,3);
        int y = kthMissing(arr2,4);
        System.out.println(k);
        System.out.println(x);
        System.out.println(y);
    }
}
