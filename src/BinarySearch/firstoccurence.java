package BinarySearch;

public class firstoccurence {
    public static int firstSearch(int[] arr, int k) {
        int lo =0, hi = arr.length - 1, idx=-1;
        while(lo<=hi) {
            int mid = (lo+hi)/2;
            if(arr[mid]>k) hi = mid -1;
            else if (arr[mid]<k) lo = mid + 1;
            else {
                idx = mid;
                hi = mid - 1;
            }
        }
        return idx;

    }

    static void main() {
        int [] arr = {-4,1,1,1,23,32,45,66,66,76,98,107,234,1123};
        int indx = firstSearch(arr,66);
        System.out.println(indx);
    }
}
