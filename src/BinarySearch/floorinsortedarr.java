package BinarySearch;
//FIND INDEX OF FLOOR (a value <= target)!!
public class floorinsortedarr {
    static int findFloor(int[] arr, int tar) {
        int lo = 0, hi = arr.length - 1, idx = -1;
        while(lo<=hi) {
            int mid = (lo + hi) /2;
            if(arr[mid]>tar) hi = mid - 1;
            else {   //arr[mid]<=tar
                idx = mid;
                lo = mid + 1; //cuz we need last occurence
            }
        }
        return idx;

    }

    static void main() {
        int [] arr = {2,3,4,6,7,9,76,342};
        int f = findFloor(arr,79);
        System.out.println(f);
    }
}
