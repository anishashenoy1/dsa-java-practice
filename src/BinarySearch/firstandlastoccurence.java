package BinarySearch;

import java.util.ArrayList;

import static java.lang.IO.print;

public class firstandlastoccurence {
    static ArrayList<Integer> find(int arr[], int tar) {
        ArrayList<Integer> ans = new ArrayList<>();
        //first occurence
        int lo =0, hi = arr.length - 1, idx=-1;
        while(lo<=hi) {
            int mid = (lo+hi)/2;
            if(arr[mid]>tar) hi = mid -1;
            else if (arr[mid]<tar) lo = mid + 1;
            else {
                idx = mid;
                hi = mid - 1;
            }
        }
        ans.add(idx);
        //last occurence
         lo =0;
         hi = arr.length - 1;
         idx=-1;
        while(lo<=hi) {
            int mid = (lo+hi)/2;
            if(arr[mid]>tar) hi = mid -1;
            else if (arr[mid]<tar) lo = mid + 1;
            else {
                idx = mid;
                lo = mid + 1;
            }
        }
        ans.add(idx);
        return ans;
    }

    static void main() {
        int [] arr = {-4,1,1,23,32,45,66,66,66,76,98,107,234,1123};
        ArrayList<Integer> ans = find(arr,66);
        print(ans);
    }
}
