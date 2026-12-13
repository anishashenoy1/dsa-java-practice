package BinarySearch;

public class RotatedSortedArray {
    static int Search(int arr[], int tar) {
        int lo = 0, hi = arr.length - 1;
        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(arr[mid]==tar) return mid;
            else if(arr[lo]<=arr[mid]){ // lo to mid is sorted
                if(arr[lo]<=tar && tar<arr[mid]) hi = mid - 1;
                else lo = mid + 1;
            }
            else{ // mid to hi is sorted
                if(arr[mid]<tar && tar<=arr[hi]) lo = mid + 1;
                else hi = mid - 1;
            }
        }
        return -1;
    }

    static void main() {
        int [] arr = { 5,6,7,1,2,3,4};
        int s = Search(arr,3);
        System.out.println(s);
    }
}
