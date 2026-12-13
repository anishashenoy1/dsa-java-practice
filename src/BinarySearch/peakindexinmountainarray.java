package BinarySearch;

public class peakindexinmountainarray {
    static int peakindx(int [] arr) {
        int lo = 1, hi = arr.length - 2;   // bcz in mountain array first and last element can never be peak value so we do this in order to avoid INDEXOUTOFBOUNDS error
        while(lo<=hi) {
            int mid = (lo+hi)/2;
            if(arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1]) return mid; // we are returning index of peak!! if u want peak thn return arr[mid]
            else if(arr[mid]>arr[mid-1] && arr[mid]<arr[mid+1]) lo = mid + 1; // increasing part
            else hi = mid - 1; //decreasing part
        }
        return 3242;
    }
    static void main() {
        int [] arr = {-3,2,4,5,7,6,5,3,2,1,0,-4};
        int idx = peakindx(arr); // index 4 is printed
        System.out.println(idx);
    }
}
