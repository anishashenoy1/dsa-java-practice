package BinarySearch;

public class SearchInSortedMatrix {
    public static boolean searchMatrix(int[][] arr, int tar) {
        int r = arr.length;
        int c = arr[0].length;
        int lo = 0, hi = r * c - 1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            int midrow = mid / c;
            int midcol = mid % c;
            if (arr[midrow][midcol] == tar) return true;
            else if (arr[midrow][midcol] >= tar) hi = mid - 1;
            else lo = mid + 1;
        }
        return false;
    }
     public static void main() {
        int [][] arr = {{1,3,5},{7,8,12},{14,17,21},{26,34,56}};
        boolean f = searchMatrix(arr, 26);
            System.out.println(f);
        }
}
