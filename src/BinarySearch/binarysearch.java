package BinarySearch;

public class binarysearch {
    static int searchInSorted(int arr[], int tar) {
        int lo = 0, hi = arr.length - 1;
        while(lo<=hi){
            int mid = (lo+hi)/2;
            if(arr[mid]>tar) hi = mid - 1;
            else if(arr[mid]<tar) lo = mid + 1;
            else {
                return mid;
            }
        }
        return -1;
    }
//ARRAY MUST BE SORTED!!!
    static void main() {
        int [] arr = {-4,1,23,32,45,66,98,107,234,1123};
        int idx = searchInSorted(arr,234);
        System.out.println(idx);
    }
}
