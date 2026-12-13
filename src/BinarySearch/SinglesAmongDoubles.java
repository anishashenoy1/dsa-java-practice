package BinarySearch;
//TO RETURN THE SINGLE ELEMENT AMONG DOUBLES
public class SinglesAmongDoubles {
    public static int singleNonDuplicate(int[] arr) {
        int n = arr.length;
        // 3 BASE CASES
        if(n==1) return arr[0];
        if(arr[0]!=arr[1]) return arr[0];
        if(arr[n-1]!=arr[n-2]) return arr[n-1];
        int lo = 0, hi = n-1;
        while(lo<=hi) {
            int mid = lo + (hi-lo)/2; // IN ORDER TO AVOID INTEGER OVERFLOW ERROR!!
            int f = mid,s=mid; // FOR MARKING FIRST AND SECOND OCCURRENCES AND CONSIDERING ENTIRE AS MID
            if(arr[mid]!=arr[mid-1] && arr[mid]!=arr[mid+1]) return arr[mid];
            else if(arr[mid]==arr[mid-1]) f = mid -1;
            else s = mid + 1;
            int leftcount = f - lo;
            int rightcount = hi - s;
            if(leftcount%2==0) lo = s + 1; // IF LEFT SIDE COUNT IS EVEN WE NEED TO TRAVERSE RIGHT SIDE OF ARRAY TO FIND SINGLE..so low = s+1 not mid+1!!!
            else hi = f - 1;
        }
        return 313254;
    }

    static void main() {
        int [] arr = {3,3,5,5,6,6,9,9,12,12,45,56,56,72,72};
        int s = singleNonDuplicate(arr);
        System.out.println(s);
    }
}
