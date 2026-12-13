package BinarySearch;

public class searchindescendingorder {
    static int searchInDesc(int arr[], int tar) {
        int lo = 0, hi = arr.length - 1;
        while(lo<=hi){
            int mid = (lo+hi)/2;
            if(arr[mid]>tar) lo = mid + 1;
            else if(arr[mid]<tar) hi = mid - 1;
            else {
                return mid;
            }
        }
        return -1;
    }
    //ARRAY MUST BE IN DESCENDING ORDER!!!
    static void main() {
        int [] arr = {78,65,63,54,48,42,33,30,24,21,17,12,9,5,0,-3,-8};
        int idx = searchInDesc(arr,17);
        System.out.println(idx); //INDEX 10
        int idx2 = searchInDesc(arr,54);
        System.out.println(idx2); //INDEX 3
    }
}
